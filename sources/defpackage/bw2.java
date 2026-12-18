package defpackage;

import java.util.function.LongSupplier;
public final class bw2 extends rv2 {
    public long d;
    public long e;
    public long f;

    public final cw2 u(fw2 fw2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? du6Var = new du6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(fw2Var, du6Var);
        return du6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
