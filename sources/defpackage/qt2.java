package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class qt2 extends ys2 {
    public int d;
    public er e;
    public TimeUnit f;

    public final rt2 u(mt2 mt2Var) {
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
            er erVar = this.e;
            if (erVar == null) {
                final long j2 = this.d;
                erVar = new LongSupplier(j2) {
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
            rt2 rt2Var = new rt2(s, erVar, this.f, this.a);
            q(mt2Var, rt2Var);
            return rt2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
