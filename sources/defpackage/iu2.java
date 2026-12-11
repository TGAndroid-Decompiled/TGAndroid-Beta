package defpackage;

import java.util.function.LongSupplier;
public final class iu2 extends zt2 {
    public long d;
    public long e;
    public long f;

    public final ju2 u(nu2 nu2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? wn6Var = new wn6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(nu2Var, wn6Var);
        return wn6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
