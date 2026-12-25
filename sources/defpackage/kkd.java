package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.util.Log;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.chromium.support_lib_boundary.WebMessageListenerBoundaryInterface;
public final class kkd implements WebMessageListenerBoundaryInterface, iq9, yra, u9, OnSuccessListener, nwd, OnCompleteListener {
    public final byte a;
    public Object b;

    public kkd(int i, byte[] bArr) {
        this.a = (byte) 9;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int c(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i2 < length && charSequence.charAt(i2) < 128) {
            i2++;
        }
        int i3 = length;
        while (true) {
            if (i2 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i2);
            if (charAt < 2048) {
                i3 += (127 - charAt) >>> 31;
                i2++;
            } else {
                int length2 = charSequence.length();
                while (i2 < length2) {
                    char charAt2 = charSequence.charAt(i2);
                    if (charAt2 < 2048) {
                        i += (127 - charAt2) >>> 31;
                    } else {
                        i += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i2) >= 65536) {
                                i2++;
                            } else {
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2);
                                throw new IllegalArgumentException(sb.toString());
                            }
                        }
                    }
                    i2++;
                }
                i3 += i;
            }
        }
        if (i3 >= length) {
            return i3;
        }
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("UTF-8 length does not fit in int: ");
        sb2.append(i3 + 4294967296L);
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int n(int i, String str) {
        int t = t(i);
        int c = c(str);
        return u(c) + c + t;
    }

    public static void p(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        char charAt;
        if (!byteBuffer.isReadOnly()) {
            char c = 57343;
            int i2 = 0;
            if (byteBuffer.hasArray()) {
                try {
                    byte[] array = byteBuffer.array();
                    int arrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
                    int remaining = byteBuffer.remaining();
                    int length = charSequence.length();
                    int i3 = remaining + arrayOffset;
                    while (i2 < length) {
                        int i4 = i2 + arrayOffset;
                        if (i4 >= i3 || (charAt = charSequence.charAt(i2)) >= 128) {
                            break;
                        }
                        array[i4] = (byte) charAt;
                        i2++;
                    }
                    if (i2 == length) {
                        i = arrayOffset + length;
                    } else {
                        i = arrayOffset + i2;
                        while (i2 < length) {
                            char charAt2 = charSequence.charAt(i2);
                            if (charAt2 < 128 && i < i3) {
                                array[i] = (byte) charAt2;
                                i++;
                            } else if (charAt2 < 2048 && i <= i3 - 2) {
                                int i5 = i + 1;
                                array[i] = (byte) ((charAt2 >>> 6) | 960);
                                i += 2;
                                array[i5] = (byte) ((charAt2 & '?') | 128);
                            } else if ((charAt2 < 55296 || c < charAt2) && i <= i3 - 3) {
                                array[i] = (byte) ((charAt2 >>> '\f') | 480);
                                int i6 = i + 2;
                                array[i + 1] = (byte) (((charAt2 >>> 6) & 63) | 128);
                                i += 3;
                                array[i6] = (byte) ((charAt2 & '?') | 128);
                            } else if (i <= i3 - 4) {
                                int i7 = i2 + 1;
                                if (i7 != charSequence.length()) {
                                    char charAt3 = charSequence.charAt(i7);
                                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                                        array[i] = (byte) ((codePoint >>> 18) | 240);
                                        array[i + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                        int i8 = i + 3;
                                        array[i + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                        i += 4;
                                        array[i8] = (byte) ((codePoint & 63) | 128);
                                        i2 = i7;
                                    } else {
                                        i2 = i7;
                                    }
                                }
                                StringBuilder sb = new StringBuilder(39);
                                sb.append("Unpaired surrogate at index ");
                                sb.append(i2 - 1);
                                throw new IllegalArgumentException(sb.toString());
                            } else {
                                StringBuilder sb2 = new StringBuilder(37);
                                sb2.append("Failed writing ");
                                sb2.append(charAt2);
                                sb2.append(" at index ");
                                sb2.append(i);
                                throw new ArrayIndexOutOfBoundsException(sb2.toString());
                            }
                            i2++;
                            c = 57343;
                        }
                    }
                    byteBuffer.position(i - byteBuffer.arrayOffset());
                    return;
                } catch (ArrayIndexOutOfBoundsException e) {
                    BufferOverflowException bufferOverflowException = new BufferOverflowException();
                    bufferOverflowException.initCause(e);
                    throw bufferOverflowException;
                }
            }
            int length2 = charSequence.length();
            while (i2 < length2) {
                char charAt4 = charSequence.charAt(i2);
                char c2 = charAt4;
                if (charAt4 >= 128) {
                    if (charAt4 < 2048) {
                        byteBuffer.put((byte) ((charAt4 >>> 6) | 960));
                    } else if (charAt4 >= 55296 && 57343 >= charAt4) {
                        int i9 = i2 + 1;
                        if (i9 != charSequence.length()) {
                            char charAt5 = charSequence.charAt(i9);
                            if (Character.isSurrogatePair(charAt4, charAt5)) {
                                int codePoint2 = Character.toCodePoint(charAt4, charAt5);
                                byteBuffer.put((byte) ((codePoint2 >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint2 >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint2 >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint2 & 63) | 128));
                                i2 = i9;
                                i2++;
                            } else {
                                i2 = i9;
                            }
                        }
                        pod.d(39, i2 - 1, "Unpaired surrogate at index ");
                        return;
                    } else {
                        byteBuffer.put((byte) ((charAt4 >>> '\f') | 480));
                        byteBuffer.put((byte) (((charAt4 >>> 6) & 63) | 128));
                    }
                    c2 = (charAt4 & '?') | 128;
                }
                byteBuffer.put((byte) c2);
                i2++;
            }
            return;
        }
        throw new ReadOnlyBufferException();
    }

    public static int s(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        if ((j & Long.MIN_VALUE) == 0) {
            return 9;
        }
        return 10;
    }

    public static int t(int i) {
        return u(i << 3);
    }

    public static int u(int i) {
        if ((i & (-128)) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        if ((i & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    @Override
    public final void a(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
        pr6 pr6Var = g5e.i;
        pr6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        g5e g5eVar = (g5e) this.b;
        byte b = g5eVar.e;
        if (b == 0) {
            pr6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (g5eVar.h == null) {
            pr6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            pr6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), g5eVar.h);
            Iterator it = new HashSet(g5eVar.b).iterator();
            while (it.hasNext()) {
                def defVar = (def) it.next();
                byte b2 = g5eVar.e;
                switch (defVar.a) {
                    case 0:
                        jjf.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        jjf jjfVar = (jjf) defVar.b;
                        jjfVar.c();
                        bvf b3 = jjfVar.c.b(jjfVar.g);
                        puf m = quf.m(b3.d());
                        m.c();
                        quf.v((quf) m.b, b2);
                        b3.e((quf) m.a());
                        jjfVar.a.a((dvf) b3.a(), 231);
                        jjfVar.i = false;
                        jjfVar.g = null;
                        break;
                }
            }
        }
        if (g5eVar.e == 2) {
            return;
        }
        g5eVar.c();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 2:
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                lud ludVar = (lud) ((vud) obj).k();
                Parcel c = ludVar.c();
                ptd.b(c, (k3c) this.b);
                try {
                    ludVar.b.transact(1, c, null, 1);
                    c.recycle();
                    taskCompletionSource.setResult(null);
                    return;
                } catch (Throwable th) {
                    c.recycle();
                    throw th;
                }
            case 3:
                dvd dvdVar = new dvd((TaskCompletionSource) obj2);
                zvd zvdVar = (zvd) ((fvd) obj).k();
                String str = ((evd) this.b).l;
                Parcel e = zvdVar.e();
                int i = kvd.a;
                e.writeStrongBinder(dvdVar);
                e.writeString(str);
                zvdVar.f(e, 2);
                return;
            case 4:
                l66 l66Var = (l66) this.b;
                jxd jxdVar = (jxd) obj;
                jxdVar.getClass();
                axd axdVar = new axd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    z3g z3gVar = (z3g) jxdVar.k();
                    Bundle B = jxdVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = i8e.a;
                    obtain.writeInt(1);
                    l66Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(axdVar);
                    z3gVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    fnf.a(Status.h, Boolean.FALSE, axdVar.c);
                    return;
                }
            case 5:
                o8g o8gVar = (o8g) obj;
                jyd jydVar = (jyd) o8gVar.k();
                b6e b6eVar = ((i6e) this.b).l;
                Parcel R = jydVar.R();
                r7e.d(R, b6eVar);
                jydVar.W(R, 18);
                jyd jydVar2 = (jyd) o8gVar.k();
                jydVar2.W(jydVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                hjf hjfVar = new hjf((TaskCompletionSource) obj2, (byte) 1);
                zyd zydVar = (zyd) ((jwf) obj).k();
                Parcel R2 = zydVar.R();
                r7e.d(R2, hjfVar);
                R2.writeStringArray((String[]) this.b);
                zydVar.W(R2, 6);
                return;
        }
    }

    @Override
    public final void b(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void d(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void e(rqa rqaVar) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void f(rqa rqaVar, boolean z) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    public final void g(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        o(i, 2);
        try {
            int u = u(str.length());
            if (u == u(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= u) {
                    byteBuffer.position(position + u);
                    p(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    m((position2 - position) - u);
                    byteBuffer.position(position2);
                    return;
                }
                throw new lp2(position + u, byteBuffer.limit());
            }
            m(c(str));
            p(str, byteBuffer);
        } catch (BufferOverflowException e) {
            lp2 lp2Var = new lp2(byteBuffer.position(), byteBuffer.limit());
            lp2Var.initCause(e);
            throw lp2Var;
        }
    }

    @Override
    public final String[] getSupportedFeatures() {
        return new String[]{"WEB_MESSAGE_LISTENER", "WEB_MESSAGE_ARRAY_BUFFER"};
    }

    @Override
    public final void h(Bitmap bitmap) {
        pr6 pr6Var = n7g.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int c = (int) jz6.c(f, 9.0f, 16.0f, 0.5f);
            float f2 = (c - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, c, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((n7g) this.b).e(0, bitmap2);
    }

    public final void i(int i, byte[] bArr) {
        o(i, 2);
        m(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new lp2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void j(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void k(rqa rqaVar, int i) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    public final void l(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new lp2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void m(int i) {
        while ((i & (-128)) != 0) {
            l((i & 127) | 128);
            i >>>= 7;
        }
        l(i);
    }

    public final void o(int i, int i2) {
        m((i << 3) | i2);
    }

    @Override
    public final void onComplete(Task task) {
        pg1.h((pg1) ((gxd) this.b).c, "launchApplication", task);
    }

    @Override
    public final void onPostMessage(android.webkit.WebView r8, java.lang.reflect.InvocationHandler r9, android.net.Uri r10, boolean r11, java.lang.reflect.InvocationHandler r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kkd.onPostMessage(android.webkit.WebView, java.lang.reflect.InvocationHandler, android.net.Uri, boolean, java.lang.reflect.InvocationHandler):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        nwf nwfVar;
        osf b2;
        lg1 lg1Var = (lg1) this.b;
        Bundle bundle = (Bundle) obj;
        if (mxe.j) {
            Context context = lg1Var.a;
            fj4 fj4Var = lg1Var.f;
            mxe mxeVar = new mxe(context, fj4Var, lg1Var.c, lg1Var.j, lg1Var.g);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE")) {
                i = bundle.getInt("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", 0);
            } else if (bundle.containsKey("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED") && bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", false)) {
                i = 1;
            } else {
                i = 0;
            }
            boolean z = bundle.getBoolean("com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED", false);
            if (i == 0) {
                if (z) {
                    i = 0;
                    z = true;
                } else {
                    return;
                }
            }
            String packageName = context.getPackageName();
            Locale locale = Locale.ROOT;
            String q = pl4.q(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            mxeVar.h = b;
            fpc.b(context);
            mxeVar.g = fpc.a().c(r81.e).a("CAST_SENDER_SDK", new pa4("proto"), f6g.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                mxeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(q, 0);
            if (i != 0) {
                z2c b3 = a3c.b();
                b3.a = new kkd(fj4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new ng4[]{y5e.c};
                b3.b = false;
                b3.d = (char) 8426;
                Task e = fj4Var.e(0, b3.a());
                ?? obj2 = new Object();
                obj2.b = mxeVar;
                obj2.c = packageName;
                obj2.a = i;
                obj2.d = sharedPreferences;
                e.addOnSuccessListener(obj2);
            }
            if (z) {
                rjf.h(sharedPreferences);
                pr6 pr6Var = nwf.i;
                synchronized (nwf.class) {
                    nwfVar = nwf.k;
                    if (nwfVar == null) {
                        nwfVar = new nwf(sharedPreferences, mxeVar, packageName);
                        nwf.k = nwfVar;
                    }
                }
                String str = nwfVar.c;
                SharedPreferences sharedPreferences2 = nwfVar.b;
                HashSet hashSet = nwfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = nwfVar.g;
                hashSet2.clear();
                nwfVar.h = 0L;
                String str2 = nwf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    nwfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                osf b4 = nwf.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = nwf.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    nwfVar.c(hashSet3);
                    nwfVar.e.post(nwfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    nwfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                nwf.a(osf.CAST_CONTEXT);
            }
        }
    }

    @Override
    public final void q(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        t9 t9Var = (t9) obj;
        Intent intent = t9Var.b;
        int i = f8e.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.Q;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = t9Var.a;
        if (i2 != -1 || i != 0) {
            f8e.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    public final void r(long j) {
        while (((-128) & j) != 0) {
            l((((int) j) & 127) | 128);
            j >>>= 7;
        }
        l((int) j);
    }

    @Override
    public final void w(rqa rqaVar, String str) {
        pg1 pg1Var = (pg1) rqaVar;
    }

    @Override
    public final void z(rqa rqaVar, String str) {
        i67 i67Var;
        pg1 pg1Var = (pg1) rqaVar;
        pr6 pr6Var = g5e.i;
        g5e g5eVar = (g5e) this.b;
        pr6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(g5eVar.e));
        if (g5eVar.a.H && g5eVar.e == 2) {
            if (g5eVar.h == null) {
                pr6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                lq9 a = g5eVar.a();
                if (a == null) {
                    pr6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    pr6Var.b("resume SessionState to current session", new Object[0]);
                    dsa dsaVar = g5eVar.h;
                    if (dsaVar != null && (i67Var = dsaVar.a) != null) {
                        lq9.k.b("resume SessionState", new Object[0]);
                        rjf.e("Must be called from the main thread.");
                        if (!a.w()) {
                            lq9.t();
                        } else {
                            lq9.x(new z0e(a, i67Var, (byte) 1));
                        }
                    }
                }
            }
        }
        g5eVar.c();
    }

    public kkd(fj4 fj4Var, String[] strArr) {
        this.a = (byte) 8;
        this.b = strArr;
    }

    public kkd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
