package defpackage;
public final class ut1 extends f87 {
    public final zw1 l;

    public ut1(zw1 zw1Var, xs1 xs1Var, at1 at1Var) {
        super(xs1Var, at1Var);
        this.l = zw1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.wb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
