package defpackage;

import java.util.function.LongSupplier;
public final class eu2 extends vt2 {
    public long d;
    public long e;
    public long f;

    public final fu2 u(ju2 ju2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? rm6Var = new rm6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ju2Var, rm6Var);
        return rm6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
