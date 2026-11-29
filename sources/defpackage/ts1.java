package defpackage;
public final class ts1 extends ey6 {
    public final zv1 x;

    public ts1(zv1 zv1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = zv1Var;
    }

    @Override
    public final void n(int i) {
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
