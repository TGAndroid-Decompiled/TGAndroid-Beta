package defpackage;

import java.util.HashMap;
public final class gu6 extends xod {
    public final HashMap l;
    public final HashMap m;

    public gu6(ni0 ni0Var) {
        super(new by6(ni0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final x57 c(sb7 sb7Var, re3 re3Var, long j) {
        return this.k.c(sb7Var, re3Var, j);
    }

    @Override
    public final uac h() {
        return new fu6(((by6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(x57 x57Var) {
        this.k.o(x57Var);
        sb7 sb7Var = (sb7) this.m.remove(x57Var);
        if (sb7Var != null) {
            this.l.remove(sb7Var);
        }
    }

    @Override
    public final sb7 z(sb7 sb7Var) {
        return sb7Var;
    }
}
