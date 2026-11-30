package defpackage;

import java.util.HashMap;
public final class ij6 extends f6d {
    public final HashMap l;
    public final HashMap m;

    public ij6(rg0 rg0Var) {
        super(new rm6(rg0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final bv6 c(z07 z07Var, vy6 vy6Var, long j) {
        return this.k.c(z07Var, vy6Var, j);
    }

    @Override
    public final qub h() {
        return new hj6(((rm6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(bv6 bv6Var) {
        this.k.o(bv6Var);
        z07 z07Var = (z07) this.m.remove(bv6Var);
        if (z07Var != null) {
            this.l.remove(z07Var);
        }
    }

    @Override
    public final z07 z(z07 z07Var) {
        return z07Var;
    }
}
