package defpackage;
public final class pu1 extends c97 {
    public final wx1 l;

    public pu1(wx1 wx1Var, tt1 tt1Var, wt1 wt1Var) {
        super(tt1Var, wt1Var);
        this.l = wx1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.yb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
