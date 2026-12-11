package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class rse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = lu3.d;
        int i2 = nu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = lu3.d;
        int i2 = nu3.a;
        return j2;
    }

    public static final long c(int i, pu3 pu3Var) {
        if (pu3Var.compareTo(pu3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, pu3Var.a));
        }
        return d(i, pu3Var);
    }

    public static final long d(long r5, defpackage.pu3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rse.d(long, pu3):long");
    }
}
