package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class i4c {
    public static final String a;
    public static final long b;
    public static final int c;
    public static final int d;
    public static final long e;
    public static final cyf f;

    static {
        String str;
        int i = n1c.a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        a = str;
        b = iof.a("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i2 = n1c.a;
        if (i2 < 2) {
            i2 = 2;
        }
        c = iof.b(i2, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        d = iof.b(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        e = TimeUnit.SECONDS.toNanos(iof.a("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = cyf.d;
    }
}
