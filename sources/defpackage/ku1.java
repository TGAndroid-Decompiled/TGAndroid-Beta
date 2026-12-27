package defpackage;
public final class ku1 extends j97 {
    public final rx1 l;

    public ku1(rx1 rx1Var, pt1 pt1Var, st1 st1Var) {
        super(pt1Var, st1Var);
        this.l = rx1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.zb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
