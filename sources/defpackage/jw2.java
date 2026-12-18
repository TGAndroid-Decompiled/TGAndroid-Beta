package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.function.LongSupplier;
public final class jw2 extends rv2 {
    public int d;
    public gs e;
    public TimeUnit f;

    public final kw2 u(fw2 fw2Var) {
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
            gs gsVar = this.e;
            if (gsVar == null) {
                final long j2 = this.d;
                gsVar = new LongSupplier(j2) {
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
            kw2 kw2Var = new kw2(s, gsVar, this.f, this.a);
            q(fw2Var, kw2Var);
            return kw2Var;
        }
        throw new IllegalStateException("ConfigTime " + s() + " without a unit");
    }

    public final void v(long j) {
        this.d = (int) j;
        this.e = null;
    }
}
