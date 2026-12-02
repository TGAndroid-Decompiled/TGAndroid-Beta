package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class mqe {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = du3.d;
        int i2 = fu3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = du3.d;
        int i2 = fu3.a;
        return j2;
    }

    public static final long c(int i, hu3 hu3Var) {
        if (hu3Var.compareTo(hu3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, hu3Var.a));
        }
        return d(i, hu3Var);
    }

    public static final long d(long r5, defpackage.hu3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mqe.d(long, hu3):long");
    }
}
