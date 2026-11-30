package defpackage;

import java.util.function.LongSupplier;
public final class os2 extends es2 {
    public long d;
    public long e;
    public long f;

    public final ps2 u(ss2 ss2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? fj6Var = new fj6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(ss2Var, fj6Var);
        return fj6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
