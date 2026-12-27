package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class srg {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = ry3.d;
        int i2 = ty3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = ry3.d;
        int i2 = ty3.a;
        return j2;
    }

    public static final long c(int i, vy3 vy3Var) {
        if (vy3Var.compareTo(vy3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, vy3Var.a));
        }
        return d(i, vy3Var);
    }

    public static final long d(long r5, defpackage.vy3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.srg.d(long, vy3):long");
    }
}
