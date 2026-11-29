package defpackage;

import java.util.HashMap;
public final class dk6 extends s6d {
    public final HashMap l;
    public final HashMap m;

    public dk6(sh0 sh0Var) {
        super(new ln6(sh0Var, false));
        this.l = new HashMap();
        this.m = new HashMap();
    }

    @Override
    public final vv6 c(s17 s17Var, oz6 oz6Var, long j) {
        return this.k.c(s17Var, oz6Var, j);
    }

    @Override
    public final cvb h() {
        return new ck6(((ln6) this.k).o, (byte) 0);
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final void o(vv6 vv6Var) {
        this.k.o(vv6Var);
        s17 s17Var = (s17) this.m.remove(vv6Var);
        if (s17Var != null) {
            this.l.remove(s17Var);
        }
    }

    @Override
    public final s17 z(s17 s17Var) {
        return s17Var;
    }
}
