package defpackage;

import java.util.HashMap;
public final class op6 extends whd {
    public final HashMap l;
    public final HashMap m;

    public op6(bi0 bi0Var) {
        super(new kt6(bi0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final h17 c(f77 f77Var, ue3 ue3Var, long j) {
        return this.k.c(f77Var, ue3Var, j);
    }

    @Override
    public final y4c h() {
        return new np6(((kt6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(h17 h17Var) {
        this.k.o(h17Var);
        f77 f77Var = (f77) this.m.remove(h17Var);
        if (f77Var != null) {
            this.l.remove(f77Var);
        }
    }

    @Override
    public final f77 z(f77 f77Var) {
        return f77Var;
    }
}
