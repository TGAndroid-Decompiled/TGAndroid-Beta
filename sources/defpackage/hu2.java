package defpackage;

import java.util.function.LongSupplier;
public final class hu2 extends xt2 {
    public long d;
    public long e;
    public long f;

    public final iu2 u(bl2 bl2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? yo6Var = new yo6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(bl2Var, yo6Var);
        return yo6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
