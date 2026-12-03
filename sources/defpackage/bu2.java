package defpackage;

import java.util.function.LongSupplier;
public final class bu2 extends rt2 {
    public long d;
    public long e;
    public long f;

    public final cu2 u(fu2 fu2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? cm6Var = new cm6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(fu2Var, cm6Var);
        return cm6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
