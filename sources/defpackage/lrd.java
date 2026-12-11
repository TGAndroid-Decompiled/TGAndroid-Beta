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
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ReadOnlyBufferException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
public final class lrd implements uha, t9, mh9, OnSuccessListener, nid, OnCompleteListener {
    public Object a;

    public lrd(Object obj) {
        this.a = obj;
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

    public static int q(int i, String str) {
        int v = v(i);
        int c = c(str);
        return w(c) + c + v;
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
                        t8d.d(39, i2 - 1, "Unpaired surrogate at index ");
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
    public final void a(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
        dk6 dk6Var = prd.i;
        dk6Var.b("onSessionEnded with error = %d", Integer.valueOf(i));
        prd prdVar = (prd) this.a;
        byte b = prdVar.e;
        if (b == 0) {
            dk6Var.b("No need to notify transferred if the transfer type is unknown", new Object[0]);
        } else if (prdVar.h == null) {
            dk6Var.b("No need to notify with null sessionState", new Object[0]);
        } else {
            dk6Var.b("notify transferred with type = %d, sessionState = %s", Integer.valueOf(b), prdVar.h);
            Iterator it = new HashSet(prdVar.b).iterator();
            while (it.hasNext()) {
                l0f l0fVar = (l0f) it.next();
                byte b2 = prdVar.e;
                switch (l0fVar.a) {
                    case 0:
                        r5f.j.b("onTransferred with type = %d", Integer.valueOf(b2));
                        r5f r5fVar = (r5f) l0fVar.b;
                        r5fVar.c();
                        lhf b3 = r5fVar.c.b(r5fVar.g);
                        zgf m = ahf.m(b3.d());
                        m.c();
                        ahf.v((ahf) m.b, b2);
                        b3.e((ahf) m.a());
                        r5fVar.a.a((nhf) b3.a(), 231);
                        r5fVar.i = false;
                        r5fVar.g = null;
                        break;
                }
            }
        }
        if (prdVar.e == 2) {
            return;
        }
        prdVar.c();
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        p5f p5fVar = new p5f((TaskCompletionSource) obj2, (byte) 1);
        eld eldVar = (eld) ((sif) obj).k();
        Parcel R = eldVar.R();
        ztd.d(R, p5fVar);
        R.writeStringArray((String[]) this.a);
        eldVar.W(R, 6);
    }

    @Override
    public final void b(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void d(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void e(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void f(Bitmap bitmap) {
        dk6 dk6Var = xtf.v;
        Bitmap bitmap2 = null;
        if (bitmap != null) {
            int width = bitmap.getWidth();
            float f = width;
            int height = bitmap.getHeight();
            int d = (int) xz6.d(f, 9.0f, 16.0f, 0.5f);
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
        ((xtf) this.a).e(0, bitmap2);
    }

    public final void g(int i, String str) {
        ByteBuffer byteBuffer = (ByteBuffer) this.a;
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
                    p((position2 - position) - w);
                    byteBuffer.position(position2);
                    return;
                }
                throw new wm2(position + w, byteBuffer.limit());
            }
            p(c(str));
            s(str, byteBuffer);
        } catch (BufferOverflowException e) {
            wm2 wm2Var = new wm2(byteBuffer.position(), byteBuffer.limit());
            wm2Var.initCause(e);
            throw wm2Var;
        }
    }

    public final void h(int i, byte[] bArr) {
        r(i, 2);
        p(bArr.length);
        int length = bArr.length;
        ByteBuffer byteBuffer = (ByteBuffer) this.a;
        if (byteBuffer.remaining() >= length) {
            byteBuffer.put(bArr, 0, length);
            return;
        }
        throw new wm2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void i(nga ngaVar, boolean z) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void j(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void k(nga ngaVar, int i) {
        we1 we1Var = (we1) ngaVar;
    }

    public final void l(int i) {
        byte b = (byte) i;
        ByteBuffer byteBuffer = (ByteBuffer) this.a;
        if (byteBuffer.hasRemaining()) {
            byteBuffer.put(b);
            return;
        }
        throw new wm2(byteBuffer.position(), byteBuffer.limit());
    }

    @Override
    public final void m(nga ngaVar, String str) {
        we1 we1Var = (we1) ngaVar;
    }

    @Override
    public final void n(Object obj) {
        Bundle extras;
        ProxyBillingActivityV2 proxyBillingActivityV2 = (ProxyBillingActivityV2) this.a;
        s9 s9Var = (s9) obj;
        Intent intent = s9Var.b;
        int i = nud.e("ProxyBillingActivityV2", intent).a;
        ResultReceiver resultReceiver = proxyBillingActivityV2.N;
        if (resultReceiver != null) {
            if (intent == null) {
                extras = null;
            } else {
                extras = intent.getExtras();
            }
            resultReceiver.send(i, extras);
        }
        int i2 = s9Var.a;
        if (i2 != -1 || i != 0) {
            nud.h("ProxyBillingActivityV2", "Alternative billing only dialog finished with resultCode " + i2 + " and billing's responseCode: " + i);
        }
        proxyBillingActivityV2.finish();
    }

    @Override
    public final void o(nga ngaVar, String str) {
        ry6 ry6Var;
        we1 we1Var = (we1) ngaVar;
        dk6 dk6Var = prd.i;
        prd prdVar = (prd) this.a;
        dk6Var.b("onSessionStarted with transferType = %d", Integer.valueOf(prdVar.e));
        if (prdVar.a.E && prdVar.e == 2) {
            if (prdVar.h == null) {
                dk6Var.b("skip restoring session state due to null SessionState", new Object[0]);
            } else {
                ph9 a = prdVar.a();
                if (a == null) {
                    dk6Var.b("skip restoring session state due to null RemoteMediaClient", new Object[0]);
                } else {
                    dk6Var.b("resume SessionState to current session", new Object[0]);
                    zha zhaVar = prdVar.h;
                    if (zhaVar != null && (ry6Var = zhaVar.a) != null) {
                        ph9.k.b("resume SessionState", new Object[0]);
                        f5f.e("Must be called from the main thread.");
                        if (!a.w()) {
                            ph9.t();
                        } else {
                            ph9.x(new gnd(a, ry6Var, (byte) 1));
                        }
                    }
                }
            }
        }
        prdVar.c();
    }

    @Override
    public final void onComplete(Task task) {
        we1.h((we1) ((hjd) this.a).c, "launchApplication", task);
    }

    @Override
    public final void onSuccess(Object obj) {
        int i;
        byte b;
        wif wifVar;
        yef b2;
        se1 se1Var = (se1) this.a;
        Bundle bundle = (Bundle) obj;
        if (uje.j) {
            Context context = se1Var.a;
            zd4 zd4Var = se1Var.f;
            uje ujeVar = new uje(context, zd4Var, se1Var.c, se1Var.j, se1Var.g);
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
            String o = ah4.o(packageName, ".client_cast_analytics_data");
            if (bundle.getLong("com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE") == 0) {
                b = 1;
            } else {
                b = 2;
            }
            ujeVar.h = b;
            pdc.b(context);
            ujeVar.g = pdc.a().c(z61.e).a("CAST_SENDER_SDK", new x54("proto"), cjf.f);
            if (bundle.containsKey("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE")) {
                ujeVar.e = Long.valueOf(bundle.getLong("com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE"));
            }
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(o, 0);
            if (i != 0) {
                esb b3 = fsb.b();
                ?? obj2 = new Object();
                obj2.a = new String[]{"com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_ERROR", "com.google.android.gms.cast.DICTIONARY_CAST_STATUS_CODES_TO_APP_SESSION_CHANGE_REASON"};
                b3.a = obj2;
                b3.c = new hb4[]{csd.c};
                b3.b = false;
                b3.d = (char) 8426;
                zd4Var.e(0, b3.a()).addOnSuccessListener(new vtf(ujeVar, packageName, i, sharedPreferences));
            }
            if (z) {
                f5f.h(sharedPreferences);
                dk6 dk6Var = wif.i;
                synchronized (wif.class) {
                    wifVar = wif.k;
                    if (wifVar == null) {
                        wifVar = new wif(sharedPreferences, ujeVar, packageName);
                        wif.k = wifVar;
                    }
                }
                String str = wifVar.c;
                SharedPreferences sharedPreferences2 = wifVar.b;
                HashSet hashSet = wifVar.f;
                String string = sharedPreferences2.getString("feature_usage_sdk_version", null);
                String string2 = sharedPreferences2.getString("feature_usage_package_name", null);
                hashSet.clear();
                HashSet hashSet2 = wifVar.g;
                hashSet2.clear();
                wifVar.h = 0L;
                String str2 = wif.j;
                if (str2.equals(string) && str.equals(string2)) {
                    wifVar.h = sharedPreferences2.getLong("feature_usage_last_report_time", 0L);
                    long currentTimeMillis = System.currentTimeMillis();
                    HashSet hashSet3 = new HashSet();
                    for (String str3 : sharedPreferences2.getAll().keySet()) {
                        if (str3.startsWith("feature_usage_timestamp_")) {
                            long j = sharedPreferences2.getLong(str3, 0L);
                            if (j != 0 && currentTimeMillis - j > 1209600000) {
                                hashSet3.add(str3);
                            } else if (str3.startsWith("feature_usage_timestamp_reported_feature_")) {
                                yef b4 = wif.b(str3.substring(41));
                                if (b4 != null) {
                                    hashSet2.add(b4);
                                    hashSet.add(b4);
                                }
                            } else if (str3.startsWith("feature_usage_timestamp_detected_feature_") && (b2 = wif.b(str3.substring(41))) != null) {
                                hashSet.add(b2);
                            }
                        }
                    }
                    wifVar.c(hashSet3);
                    wifVar.e.post(wifVar.d);
                } else {
                    HashSet hashSet4 = new HashSet();
                    for (String str4 : sharedPreferences2.getAll().keySet()) {
                        if (str4.startsWith("feature_usage_timestamp_")) {
                            hashSet4.add(str4);
                        }
                    }
                    hashSet4.add("feature_usage_last_report_time");
                    wifVar.c(hashSet4);
                    sharedPreferences2.edit().putString("feature_usage_sdk_version", str2).putString("feature_usage_package_name", str).apply();
                }
                wif.a(yef.CAST_CONTEXT);
            }
        }
    }

    public final void p(int i) {
        while ((i & (-128)) != 0) {
            l((i & 127) | 128);
            i >>>= 7;
        }
        l(i);
    }

    public final void r(int i, int i2) {
        p((i << 3) | i2);
    }

    public final void t(long j) {
        while (((-128) & j) != 0) {
            l((((int) j) & 127) | 128);
            j >>>= 7;
        }
        l((int) j);
    }
}
