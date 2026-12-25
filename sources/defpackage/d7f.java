package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class d7f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = vy3.d;
        int i2 = xy3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = vy3.d;
        int i2 = xy3.a;
        return j2;
    }

    public static final long c(int i, zy3 zy3Var) {
        if (zy3Var.compareTo(zy3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, zy3Var.a));
        }
        return d(i, zy3Var);
    }

    public static final long d(long r5, defpackage.zy3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7f.d(long, zy3):long");
    }
}
