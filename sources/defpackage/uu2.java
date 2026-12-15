package defpackage;

import java.util.function.LongSupplier;
public final class uu2 extends lu2 {
    public long d;
    public long e;
    public long f;

    public final vu2 u(yu2 yu2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? uo6Var = new uo6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(yu2Var, uo6Var);
        return uo6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
