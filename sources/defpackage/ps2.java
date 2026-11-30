package defpackage;

import java.util.function.LongSupplier;
public final class ps2 extends fs2 {
    public long d;
    public long e;
    public long f;

    public final qs2 u(ts2 ts2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? jk6Var = new jk6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ts2Var, jk6Var);
        return jk6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
