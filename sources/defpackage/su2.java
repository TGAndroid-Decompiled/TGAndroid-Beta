package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class su2 extends au2 {
    public int d;
    public es e;
    public TimeUnit f;

    public final tu2 u(ou2 ou2Var) {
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
            es esVar = this.e;
            if (esVar == null) {
                final long j2 = this.d;
                esVar = new LongSupplier(j2) {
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
            tu2 tu2Var = new tu2(s, esVar, this.f, this.a);
            q(ou2Var, tu2Var);
            return tu2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
