package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class jpe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = jt3.d;
        int i2 = lt3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = jt3.d;
        int i2 = lt3.a;
        return j2;
    }

    public static final long c(int i, nt3 nt3Var) {
        if (nt3Var.compareTo(nt3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, nt3Var.a));
        }
        return d(i, nt3Var);
    }

    public static final long d(long r5, defpackage.nt3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jpe.d(long, nt3):long");
    }
}
