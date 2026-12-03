package defpackage;

import java.util.HashMap;
public final class fm6 extends aad {
    public final HashMap l;
    public final HashMap m;

    public fm6(qh0 qh0Var) {
        super(new mp6(qh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final vx6 c(t37 t37Var, p17 p17Var, long j) {
        return this.k.c(t37Var, p17Var, j);
    }

    @Override
    public final wxb h() {
        return new em6(((mp6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(vx6 vx6Var) {
        this.k.o(vx6Var);
        t37 t37Var = (t37) this.m.remove(vx6Var);
        if (t37Var != null) {
            this.l.remove(t37Var);
        }
    }

    @Override
    public final t37 z(t37 t37Var) {
        return t37Var;
    }
}
