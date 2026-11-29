package defpackage;

import java.util.function.LongSupplier;
public final class lt2 extends bt2 {
    public long d;
    public long e;
    public long f;

    public final mt2 u(pt2 pt2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? ak6Var = new ak6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(pt2Var, ak6Var);
        return ak6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
