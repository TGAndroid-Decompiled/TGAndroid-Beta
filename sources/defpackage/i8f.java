package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class i8f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = xy3.d;
        int i2 = zy3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = xy3.d;
        int i2 = zy3.a;
        return j2;
    }

    public static final long c(int i, bz3 bz3Var) {
        if (bz3Var.compareTo(bz3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, bz3Var.a));
        }
        return d(i, bz3Var);
    }

    public static final long d(long r5, defpackage.bz3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i8f.d(long, bz3):long");
    }
}
