package defpackage;

import java.util.function.LongSupplier;
public final class ju2 extends au2 {
    public long d;
    public long e;
    public long f;

    public final ku2 u(ou2 ou2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? xn6Var = new xn6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ou2Var, xn6Var);
        return xn6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
