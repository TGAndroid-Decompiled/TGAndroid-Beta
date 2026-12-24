package defpackage;

import java.util.function.LongSupplier;
public final class ex2 extends uw2 {
    public long d;
    public long e;
    public long f;

    public final fx2 u(ix2 ix2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? nv6Var = new nv6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ix2Var, nv6Var);
        return nv6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
