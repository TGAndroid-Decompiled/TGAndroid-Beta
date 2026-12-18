package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class v5f {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = px3.d;
        int i2 = rx3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = px3.d;
        int i2 = rx3.a;
        return j2;
    }

    public static final long c(int i, tx3 tx3Var) {
        if (tx3Var.compareTo(tx3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, tx3Var.a));
        }
        return d(i, tx3Var);
    }

    public static final long d(long r5, defpackage.tx3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v5f.d(long, tx3):long");
    }
}
