package defpackage;

import java.util.function.LongSupplier;
public final class iu2 extends yt2 {
    public long d;
    public long e;
    public long f;

    public final ju2 u(cl2 cl2Var) {
        boolean z;
        long j = this.d;
        if (j >= this.e && j <= this.f) {
            z = true;
        } else {
            z = false;
        }
        r(z, Long.valueOf(j));
        final long j2 = this.d;
        ?? tp6Var = new tp6(s(), new LongSupplier() {
            @Override
            public final long getAsLong() {
                return j2;
            }
        }, this.e, this.f, this.a);
        q(cl2Var, tp6Var);
        return tp6Var;
    }

    public final void v() {
        this.e = 0L;
        this.f = Long.MAX_VALUE;
    }
}
