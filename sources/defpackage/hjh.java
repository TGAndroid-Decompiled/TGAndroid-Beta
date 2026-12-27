package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
public final class hjh {
    public static final Charset b = Charset.forName("UTF-8");
    public static final sh8 c;
    public static final sh8 d;
    public static final ConcurrentHashMap e;
    public static final HashMap f;
    public static Boolean g;
    public static Long h;
    public static final rjf i;
    public final Context a;

    static {
        sh8 sh8Var = new sh8(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:samplingrules_", "LogSamplingRules__", false, (byte) 27);
        c = sh8Var;
        d = new sh8(Uri.parse("content://com.google.android.gms.phenotype/com.google.android.gms.clearcut.public"), "gms:playlog:service:sampling_", "LogSampling__", false, (byte) 27);
        e = new ConcurrentHashMap();
        f = new HashMap();
        g = null;
        h = null;
        i = new rjf(sh8Var, "enable_log_sampling_rules", Boolean.FALSE, (byte) 0);
    }

    public hjh(Context context) {
        this.a = context;
        if (context != null) {
            iif.b(context);
        }
    }

    public static long a(long j, String str) {
        if (str != null && !str.isEmpty()) {
            byte[] bytes = str.getBytes(b);
            ByteBuffer allocate = ByteBuffer.allocate(bytes.length + 8);
            allocate.put(bytes);
            allocate.putLong(j);
            return thh.c(allocate.array());
        }
        return thh.c(ByteBuffer.allocate(8).putLong(j).array());
    }

    public static boolean b(long j, long j2, long j3) {
        if (j2 >= 0 && j3 > 0) {
            if (j < 0) {
                j = ((j & Long.MAX_VALUE) % j3) + (Long.MAX_VALUE % j3) + 1;
            }
            if (j % j3 >= j2) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean c(Context context) {
        boolean z;
        Boolean bool = g;
        if (bool == null) {
            if (qaf.a(context).a.checkCallingOrSelfPermission("com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            g = bool;
        }
        return bool.booleanValue();
    }

    public static long d(Context context) {
        Object obj;
        long j = 0;
        Long l = 0L;
        Long l2 = h;
        if (l2 == null) {
            if (context == null) {
                return 0L;
            }
            if (c(context)) {
                ContentResolver contentResolver = context.getContentResolver();
                Uri uri = jth.a;
                synchronized (jth.class) {
                    jth.c(contentResolver);
                    obj = jth.k;
                }
                HashMap hashMap = jth.i;
                Long l3 = (Long) jth.a(hashMap, "android_id", l);
                if (l3 != null) {
                    j = l3.longValue();
                } else {
                    String b2 = jth.b(contentResolver, "android_id");
                    if (b2 != null) {
                        try {
                            long parseLong = Long.parseLong(b2);
                            l3 = Long.valueOf(parseLong);
                            j = parseLong;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    jth.e(obj, hashMap, "android_id", l3);
                }
                l = Long.valueOf(j);
            }
            h = l;
        } else {
            l = l2;
        }
        return l.longValue();
    }
}
