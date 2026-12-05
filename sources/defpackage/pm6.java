package defpackage;

import java.util.HashMap;
public final class pm6 extends pbd {
    public final HashMap l;
    public final HashMap m;

    public pm6(qh0 qh0Var) {
        super(new wp6(qh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final gy6 c(d47 d47Var, z17 z17Var, long j) {
        return this.k.c(d47Var, z17Var, j);
    }

    @Override
    public final nzb h() {
        return new om6(((wp6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(gy6 gy6Var) {
        this.k.o(gy6Var);
        d47 d47Var = (d47) this.m.remove(gy6Var);
        if (d47Var != null) {
            this.l.remove(d47Var);
        }
    }

    @Override
    public final d47 z(d47 d47Var) {
        return d47Var;
    }
}
