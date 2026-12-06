package defpackage;

import java.util.HashMap;
public final class um6 extends vbd {
    public final HashMap l;
    public final HashMap m;

    public um6(uh0 uh0Var) {
        super(new cq6(uh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final ly6 c(j47 j47Var, f27 f27Var, long j) {
        return this.k.c(j47Var, f27Var, j);
    }

    @Override
    public final uzb h() {
        return new tm6(((cq6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(ly6 ly6Var) {
        this.k.o(ly6Var);
        j47 j47Var = (j47) this.m.remove(ly6Var);
        if (j47Var != null) {
            this.l.remove(j47Var);
        }
    }

    @Override
    public final j47 z(j47 j47Var) {
        return j47Var;
    }
}
