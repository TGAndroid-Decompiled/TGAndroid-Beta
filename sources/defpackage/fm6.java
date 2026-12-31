package defpackage;

import java.util.HashMap;
public final class fm6 extends lcg {
    public final HashMap l;
    public final HashMap m;

    public fm6(li0 li0Var) {
        super(new sp6(li0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final px6 c(k37 k37Var, oh2 oh2Var, long j) {
        return this.k.c(k37Var, oh2Var, j);
    }

    @Override
    public final zye h() {
        return new em6(((sp6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(px6 px6Var) {
        this.k.o(px6Var);
        k37 k37Var = (k37) this.m.remove(px6Var);
        if (k37Var != null) {
            this.l.remove(k37Var);
        }
    }

    @Override
    public final k37 z(k37 k37Var) {
        return k37Var;
    }
}
