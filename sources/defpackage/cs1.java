package defpackage;
public final class cs1 extends vz6 {
    public final wu1 l;

    public cs1(wu1 wu1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.l = wu1Var;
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
