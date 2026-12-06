package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class nu2 extends vt2 {
    public int d;
    public xr e;
    public TimeUnit f;

    public final ou2 u(ju2 ju2Var) {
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
            xr xrVar = this.e;
            if (xrVar == null) {
                final long j2 = this.d;
                xrVar = new LongSupplier(j2) {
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
            ou2 ou2Var = new ou2(s, xrVar, this.f, this.a);
            q(ju2Var, ou2Var);
            return ou2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
