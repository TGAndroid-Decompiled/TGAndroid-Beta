package defpackage;

import java.util.HashMap;
public final class qv6 extends mrd {
    public final HashMap l;
    public final HashMap m;

    public qv6(nj0 nj0Var) {
        super(new mz6(nj0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final j77 c(fd7 fd7Var, b73 b73Var, long j) {
        return this.k.c(fd7Var, b73Var, j);
    }

    @Override
    public final wcc h() {
        return new pv6(((mz6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(j77 j77Var) {
        this.k.o(j77Var);
        fd7 fd7Var = (fd7) this.m.remove(j77Var);
        if (fd7Var != null) {
            this.l.remove(fd7Var);
        }
    }

    @Override
    public final fd7 z(fd7 fd7Var) {
        return fd7Var;
    }
}
