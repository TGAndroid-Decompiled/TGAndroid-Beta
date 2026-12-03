package defpackage;

import java.util.HashMap;
public final class dm6 extends aad {
    public final HashMap l;
    public final HashMap m;

    public dm6(ph0 ph0Var) {
        super(new kp6(ph0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final tx6 c(r37 r37Var, n17 n17Var, long j) {
        return this.k.c(r37Var, n17Var, j);
    }

    @Override
    public final wxb h() {
        return new cm6(((kp6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(tx6 tx6Var) {
        this.k.o(tx6Var);
        r37 r37Var = (r37) this.m.remove(tx6Var);
        if (r37Var != null) {
            this.l.remove(r37Var);
        }
    }

    @Override
    public final r37 z(r37 r37Var) {
        return r37Var;
    }
}
