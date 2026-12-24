package defpackage;

import java.util.function.LongSupplier;
public final class su2 extends ju2 {
    public long d;
    public long e;
    public long f;

    public final tu2 u(wu2 wu2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? lp6Var = new lp6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(wu2Var, lp6Var);
        return lp6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
