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
public final class obd implements kc9, vca, r9, OnSuccessListener, zcd, OnCompleteListener {
    public final byte a;
    public Object b;

    public obd(int i, byte[] bArr) {
        this.a = (byte) 6;
        ByteBuffer wrap = ByteBuffer.wrap(bArr, 0, i);
        this.b = wrap;
        wrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public static int h(CharSequence charSequence) {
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

    public static int o(int i, String str) {
        int v = v(i);
        int h = h(str);
        return w(h) + h + v;
    }

    public static void s(CharSequence charSequence, ByteBuffer byteBuffer) {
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
                        w3d.d(39, i2 - 1, "Unpaired surrogate at index ");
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

    public static int u(long j) {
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

    public static int v(int i) {
        return w(i << 3);
    }

    public static int w(int i) {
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
    public final void a(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
        hg6 hg6Var = yld.i;
        hg6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        yld yldVar = (yld) this.b;
        byte b = yldVar.e;
        if (b == 0) {
            hg6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (yldVar.h == null) {
            hg6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            hg6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), yldVar.h);
            Iterator it = new HashSet(yldVar.b).iterator();
            while (it.hasNext()) {
                yue yueVar = (yue) it.next();
                byte b2 = yldVar.e;
                switch (yueVar.a) {
                    case 0:
                        e0f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        e0f e0fVar = (e0f) yueVar.b;
                        e0fVar.c();
                        wbf b3 = e0fVar.c.b(e0fVar.g);
                        kbf m = lbf.m(b3.d());
                        m.c();
                        lbf.v((lbf) m.b, b2);
                        b3.e((lbf) m.a());
                        e0fVar.a.a((ybf) b3.a(), 231);
                        e0fVar.i = false;
                        e0fVar.g = null;
                        break;
                }
            }
        }
        if (yldVar.e == 2) {
            return;
        }
        yldVar.c();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                qbd qbdVar = new qbd((TaskCompletionSource) obj2);
                mcd mcdVar = (mcd) ((sbd) obj).k();
                String str = ((rbd) this.b).l;
                Parcel e = mcdVar.e();
                int i = xbd.a;
                e.writeStrongBinder(qbdVar);
                e.writeString(str);
                mcdVar.f(e, 2);
                return;
            case 1:
                kv5 kv5Var = (kv5) this.b;
                wdd wddVar = (wdd) obj;
                wddVar.getClass();
                ndd nddVar = new ndd((TaskCompletionSource) obj2, (byte) 1);
                try {
                    vkf vkfVar = (vkf) wddVar.k();
                    Bundle B = wddVar.B();
                    Parcel obtain = Parcel.obtain();
                    obtain.writeInterfaceToken("com.google.android.gms.wallet.internal.IOwService");
                    int i2 = apd.a;
                    obtain.writeInt(1);
                    kv5Var.writeToParcel(obtain, 0);
                    obtain.writeInt(1);
                    B.writeToParcel(obtain, 0);
                    obtain.writeStrongBinder(nddVar);
                    vkfVar.a.transact(14, obtain, null, 1);
                    obtain.recycle();
                    return;
                } catch (RemoteException e2) {
                    Log.e("WalletClientImpl", "RemoteException during isReadyToPay", e2);
                    Bundle bundle = Bundle.EMPTY;
                    g3f.a(Status.h, Boolean.FALSE, nddVar.c);
                    return;
                }
            case 2:
                kpf kpfVar = (kpf) obj;
                zed zedVar = (zed) kpfVar.k();
                tmd tmdVar = ((and) this.b).l;
                Parcel R = zedVar.R();
                jod.d(R, tmdVar);
                zedVar.W(R, 18);
                zed zedVar2 = (zed) kpfVar.k();
                zedVar2.W(zedVar2.R(), 17);
                ((TaskCompletionSource) obj2).setResult(null);
                return;
            default:
                c0f c0fVar = new c0f((TaskCompletionSource) obj2, (byte) 1);
                pfd pfdVar = (pfd) ((edf) obj).k();
                Parcel R2 = pfdVar.R();
                jod.d(R2, c0fVar);
                R2.writeStringArray((String[]) this.b);
                pfdVar.W(R2, 6);
                return;
        }
    }

    @Override
    public final void b(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void c(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.b;
        q9 q9Var = (q9) obj;
        Intent intent = q9Var.b;
        int i = xod.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = q9Var.a;
        if (i2 != -1 || i != 0) {
            xod.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void d(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void e(oba obaVar) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void f(oba obaVar, boolean z) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void g(Bitmap bitmap) {
        hg6 hg6Var = jof.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) ow6.d(f, 9.0f, 16.0f, 0.5f);
            float f2 = (d - height) / 2.0f;
            RectF rectF = new RectF(0.0f, f2, f, height + f2);
            Bitmap.Config config = bitmap.getConfig();
            if (config == null) {
                config = Bitmap.Config.ARGB_8888;
            }
            Bitmap createBitmap = Bitmap.createBitmap(width, d, config);
            new Canvas(createBitmap).drawBitmap(bitmap, (Rect) null, rectF, (Paint) null);
            bitmap2 = createBitmap;
        }
        ((jof) this.b).e(0, bitmap2);
    }

    public final void i(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        r(i, 2);
        try {
            int w = w(str.length());
            if (w == w(str.length() * 3)) {
                int position = byteBuffer.position();
                if (byteBuffer.remaining() >= w) {
                    byteBuffer.position(position + w);
                    s(str, byteBuffer);
                    int position2 = byteBuffer.position();
                    byteBuffer.position(position);
                    n((position2 - position) - w);
                    byteBuffer.position(position2);
                    return;
                }
                throw new dm2(position + w, byteBuffer.limit());
            }
            n(h(str));
            s(str, byteBuffer);
        } catch (BufferOverflowException e) {
            dm2 dm2Var = new dm2(byteBuffer.position(), byteBuffer.limit());
            dm2Var.initCause(e);
            throw dm2Var;
        }
    }

    @Override
    public final void j(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void k(oba obaVar, int i) {
        ne1 ne1Var = (ne1) obaVar;
    }

    public final void l(int i, byte[] bArr) {
        r(i, 2);
        n(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new dm2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void m(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.b;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new dm2(byteBuffer.position(), byteBuffer.limit());
    }

    public final void n(int i) {
        while ((i & (-128)) != 0) {
            m((i & 127) | 128);
            i >>>= 7;
        }
        m(i);
    }

    @Override
    public final void onComplete(Task task) {
        ne1.h((ne1) ((tdd) this.b).c, "launchApplication", task);
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        idf idfVar;
        k9f b2;
        je1 je1Var = (je1) this.b;
        Bundle bundle = (Bundle) obj;
        if (gee.j) {
            Context context = je1Var.a;
            tb4 tb4Var = je1Var.f;
            gee geeVar = new gee(context, tb4Var, je1Var.c, je1Var.j, je1Var.g);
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
            String o = te4.o(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            geeVar.h = b;
            i8c.b(context);
            geeVar.g = i8c.a().c(q61.e).a("CAST_SENDER_SDK", new s44("proto"), odf.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                geeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                xmb b3 = ymb.b();
                b3.a = new obd(tb4Var, new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"});
                b3.c = new da4[]{kmd.c};
                b3.b = false;
                b3.d = (char) 8426;
                tb4Var.e(0, b3.a()).addOnSuccessListener(new hof(geeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                hze.h(sharedPreferences);
                hg6 hg6Var = idf.i;
                synchronized (idf.class) {
                    idfVar = idf.k;
                    if (idfVar == null) {
                        idfVar = new idf(sharedPreferences, geeVar, packageName);
                        idf.k = idfVar;
                    }
                }
                String str = idfVar.c;
                SharedPreferences sharedPreferences2 = idfVar.b;
                HashSet hashSet = idfVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = idfVar.g;
                hashSet2.clear();
                idfVar.h = 0L;
                String str2 = idf.j;
                if (str2.equals(string) && str.equals(string2)) {
                    idfVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                k9f b4 = idf.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = idf.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    idfVar.c(hashSet3);
                    idfVar.e.post(idfVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    idfVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                idf.a(k9f.CAST_CONTEXT);
            }
        }
    }

    @Override
    public final void p(oba obaVar, String str) {
        ne1 ne1Var = (ne1) obaVar;
    }

    @Override
    public final void q(oba obaVar, String str) {
        iv6 iv6Var;
        ne1 ne1Var = (ne1) obaVar;
        hg6 hg6Var = yld.i;
        yld yldVar = (yld) this.b;
        hg6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(yldVar.e));
        if (yldVar.a.E && yldVar.e == 2) {
            if (yldVar.h == null) {
                hg6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                nc9 a = yldVar.a();
                if (a == null) {
                    hg6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    hg6Var.b("resume SessionState to current session", new Object[0]);
                    ada adaVar = yldVar.h;
                    if (adaVar != null && (iv6Var = adaVar.a) != null) {
                        nc9.k.b("resume SessionState", new Object[0]);
                        hze.e("Must be called from the main thread.");
                        if (!a.w()) {
                            nc9.t();
                        } else {
                            nc9.x(new qhd(a, iv6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        yldVar.c();
    }

    public final void r(int i, int i2) {
        n((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            m((((int) j) & 127) | 128);
            j >>>= 7;
        }
        m((int) j);
    }

    public obd(tb4 tb4Var, String[] strArr) {
        this.a = (byte) 5;
        this.b = strArr;
    }

    public obd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
