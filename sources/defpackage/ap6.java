package defpackage;

import java.util.HashMap;
public final class ap6 extends med {
    public final HashMap l;
    public final HashMap m;

    public ap6(bi0 bi0Var) {
        super(new hs6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final f07 c(c67 c67Var, y37 y37Var, long j) {
        return this.k.c(c67Var, y37Var, j);
    }

    @Override
    public final l2c h() {
        return new zo6(((hs6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(f07 f07Var) {
        this.k.o(f07Var);
        c67 c67Var = (c67) this.m.remove(f07Var);
        if (c67Var != null) {
            this.l.remove(c67Var);
        }
    }

    @Override
    public final c67 z(c67 c67Var) {
        return c67Var;
    }
}
