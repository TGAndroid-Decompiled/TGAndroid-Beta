package defpackage;

import java.util.function.LongSupplier;
public final class au2 extends qt2 {
    public long d;
    public long e;
    public long f;

    public final bu2 u(eu2 eu2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? am6Var = new am6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(eu2Var, am6Var);
        return am6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
