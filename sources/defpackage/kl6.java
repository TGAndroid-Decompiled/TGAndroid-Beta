package defpackage;

import java.util.HashMap;
public final class kl6 extends b9d {
    public final HashMap l;
    public final HashMap m;

    public kl6(ch0 ch0Var) {
        super(new so6(ch0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final cx6 c(z27 z27Var, v07 v07Var, long j) {
        return this.k.c(z27Var, v07Var, j);
    }

    @Override
    public final cxb h() {
        return new jl6(((so6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(cx6 cx6Var) {
        this.k.o(cx6Var);
        z27 z27Var = (z27) this.m.remove(cx6Var);
        if (z27Var != null) {
            this.l.remove(z27Var);
        }
    }

    @Override
    public final z27 z(z27 z27Var) {
        return z27Var;
    }
}
