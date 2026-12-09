package defpackage;
public final class et1 extends z17 {
    public final kw1 x;

    public et1(kw1 kw1Var, hs1 hs1Var, ks1 ks1Var) {
        super(hs1Var, ks1Var);
        this.x = kw1Var;
    }

    @Override
    public final void o(int i) {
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
