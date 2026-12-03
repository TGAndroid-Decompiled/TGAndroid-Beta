package defpackage;
public final class us1 extends e07 {
    public final cw1 x;

    public us1(cw1 cw1Var, xr1 xr1Var, as1 as1Var) {
        super(xr1Var, as1Var);
        this.x = cw1Var;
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
