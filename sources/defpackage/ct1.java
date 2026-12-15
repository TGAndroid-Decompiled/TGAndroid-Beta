package defpackage;
public final class ct1 extends k27 {
    public final gw1 l;

    public ct1(gw1 gw1Var, es1 es1Var, hs1 hs1Var) {
        super(es1Var, hs1Var);
        this.l = gw1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.sb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
