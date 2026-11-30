package defpackage;
public final class vr1 extends lx6 {
    public final cv1 x;

    public vr1(cv1 cv1Var, yq1 yq1Var, br1 br1Var) {
        super(yq1Var, br1Var);
        this.x = cv1Var;
    }

    @Override
    public final void l(int i) {
        if (this.x.ob) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
