package defpackage;

import java.util.HashMap;
public final class ao6 extends ocd {
    public final HashMap l;
    public final HashMap m;

    public ao6(ai0 ai0Var) {
        super(new jr6(ai0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final qz6 c(n57 n57Var, j37 j37Var, long j) {
        return this.k.c(n57Var, j37Var, j);
    }

    @Override
    public final o0c h() {
        return new zn6(((jr6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(qz6 qz6Var) {
        this.k.o(qz6Var);
        n57 n57Var = (n57) this.m.remove(qz6Var);
        if (n57Var != null) {
            this.l.remove(n57Var);
        }
    }

    @Override
    public final n57 z(n57 n57Var) {
        return n57Var;
    }
}
