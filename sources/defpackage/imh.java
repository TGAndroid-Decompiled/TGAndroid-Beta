package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class imh {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = rv3.d;
        int i2 = tv3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = rv3.d;
        int i2 = tv3.a;
        return j2;
    }

    public static final long c(int i, vv3 vv3Var) {
        if (vv3Var.compareTo(vv3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, vv3Var.a));
        }
        return d(i, vv3Var);
    }

    public static final long d(long r5, defpackage.vv3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.imh.d(long, vv3):long");
    }
}
