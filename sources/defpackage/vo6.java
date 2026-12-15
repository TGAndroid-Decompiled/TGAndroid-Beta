package defpackage;

import java.util.HashMap;
public final class vo6 extends zdd {
    public final HashMap l;
    public final HashMap m;

    public vo6(bi0 bi0Var) {
        super(new cs6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        return this.k.c(w57Var, s37Var, j);
    }

    @Override
    public final a2c h() {
        return new uo6(((cs6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(zz6 zz6Var) {
        this.k.o(zz6Var);
        w57 w57Var = (w57) this.m.remove(zz6Var);
        if (w57Var != null) {
            this.l.remove(w57Var);
        }
    }

    @Override
    public final w57 z(w57 w57Var) {
        return w57Var;
    }
}
