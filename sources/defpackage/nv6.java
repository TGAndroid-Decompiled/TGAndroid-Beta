package defpackage;

import java.util.HashMap;
public final class nv6 extends dqd {
    public final HashMap l;
    public final HashMap m;

    public nv6(nj0 nj0Var) {
        super(new xy6(nj0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final u67 c(qc7 qc7Var, z63 z63Var, long j) {
        return this.k.c(qc7Var, z63Var, j);
    }

    @Override
    public final lbc h() {
        return new mv6(((xy6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(u67 u67Var) {
        this.k.o(u67Var);
        qc7 qc7Var = (qc7) this.m.remove(u67Var);
        if (qc7Var != null) {
            this.l.remove(qc7Var);
        }
    }

    @Override
    public final qc7 z(qc7 qc7Var) {
        return qc7Var;
    }
}
