package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class bse {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = fu3.d;
        int i2 = hu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = fu3.d;
        int i2 = hu3.a;
        return j2;
    }

    public static final long c(int i, ju3 ju3Var) {
        if (ju3Var.compareTo(ju3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, ju3Var.a));
        }
        return d(i, ju3Var);
    }

    public static final long d(long r5, defpackage.ju3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bse.d(long, ju3):long");
    }
}
