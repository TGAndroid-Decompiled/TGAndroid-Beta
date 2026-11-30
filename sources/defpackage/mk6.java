package defpackage;

import java.util.HashMap;
public final class mk6 extends y7d {
    public final HashMap l;
    public final HashMap m;

    public mk6(rg0 rg0Var) {
        super(new un6(rg0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final ew6 c(a27 a27Var, wz6 wz6Var, long j) {
        return this.k.c(a27Var, wz6Var, j);
    }

    @Override
    public final xvb h() {
        return new lk6(((un6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(ew6 ew6Var) {
        this.k.o(ew6Var);
        a27 a27Var = (a27) this.m.remove(ew6Var);
        if (a27Var != null) {
            this.l.remove(a27Var);
        }
    }

    @Override
    public final a27 z(a27 a27Var) {
        return a27Var;
    }
}
