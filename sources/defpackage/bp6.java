package defpackage;

import java.util.HashMap;
public final class bp6 extends b1g {
    public final HashMap l;
    public final HashMap m;

    public bp6(ri0 ri0Var) {
        super(new gs6(ri0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final f07 c(a67 a67Var, bl2 bl2Var, long j) {
        return this.k.c(a67Var, bl2Var, j);
    }

    @Override
    public final cne h() {
        return new ap6(((gs6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(f07 f07Var) {
        this.k.o(f07Var);
        a67 a67Var = (a67) this.m.remove(f07Var);
        if (a67Var != null) {
            this.l.remove(a67Var);
        }
    }

    @Override
    public final a67 z(a67 a67Var) {
        return a67Var;
    }
}
