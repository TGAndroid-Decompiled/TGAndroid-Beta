package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class mx2 extends uw2 {
    public int d;
    public gt e;
    public TimeUnit f;

    public final nx2 u(ix2 ix2Var) {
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
            gt gtVar = this.e;
            if (gtVar == null) {
                final long j2 = this.d;
                gtVar = new LongSupplier(j2) {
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
            nx2 nx2Var = new nx2(s, gtVar, this.f, this.a);
            q(ix2Var, nx2Var);
            return nx2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
