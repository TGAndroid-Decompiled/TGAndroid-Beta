package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class gse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = ju3.d;
        int i2 = lu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = ju3.d;
        int i2 = lu3.a;
        return j2;
    }

    public static final long c(int i, nu3 nu3Var) {
        if (nu3Var.compareTo(nu3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, nu3Var.a));
        }
        return d(i, nu3Var);
    }

    public static final long d(long r5, defpackage.nu3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gse.d(long, nu3):long");
    }
}
