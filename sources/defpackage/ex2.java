package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class ex2 extends mw2 {
    public int d;
    public et e;
    public TimeUnit f;

    public final fx2 u(ax2 ax2Var) {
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
            et etVar = this.e;
            if (etVar == null) {
                final long j2 = this.d;
                etVar = new LongSupplier(j2) {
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
            fx2 fx2Var = new fx2(s, etVar, this.f, this.a);
            q(ax2Var, fx2Var);
            return fx2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
