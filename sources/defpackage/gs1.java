package defpackage;
public final class gs1 extends kz6 {
    public final ov1 x;

    public gs1(ov1 ov1Var, jr1 jr1Var, mr1 mr1Var) {
        super(jr1Var, mr1Var);
        this.x = ov1Var;
    }

    @Override
    public final void p(int i) {
        if (this.x.pb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
