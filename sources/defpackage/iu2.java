package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class iu2 extends qt2 {
    public int d;
    public rr e;
    public TimeUnit f;

    public final ju2 u(eu2 eu2Var) {
        boolean z;
        if (this.e == null) {
            long j = this.d;
            if (j >= 0 && j <= Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            r(z, Long.valueOf(j));
        }
        if (this.f != null) {
            String s = s();
            rr rrVar = this.e;
            if (rrVar == null) {
                final long j2 = this.d;
                rrVar = new LongSupplier(j2) {
                    public final int a;

                    {
                        this.a = (int) j2;
                    }

                    @Override
                    public final long getAsLong() {
                        return this.a;
                    }
                };
            }
            ju2 ju2Var = new ju2(s, rrVar, this.f, this.a);
            q(eu2Var, ju2Var);
            return ju2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
