package defpackage;

import java.util.concurrent.TimeUnit;
public abstract class rih {
    public static final long a(long j) {
        long j2 = (j << 1) + 1;
        int i = qv3.d;
        int i2 = sv3.a;
        return j2;
    }

    public static final long b(long j) {
        long j2 = j << 1;
        int i = qv3.d;
        int i2 = sv3.a;
        return j2;
    }

    public static final long c(int i, uv3 uv3Var) {
        if (uv3Var.compareTo(uv3.SECONDS) <= 0) {
            return b(TimeUnit.NANOSECONDS.convert(i, uv3Var.a));
        }
        return d(i, uv3Var);
    }

    public static final long d(long r5, defpackage.uv3 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rih.d(long, uv3):long");
    }
}
