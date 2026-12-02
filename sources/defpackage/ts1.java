package defpackage;
public final class ts1 extends e07 {
    public final bw1 x;

    public ts1(bw1 bw1Var, wr1 wr1Var, zr1 zr1Var) {
        super(wr1Var, zr1Var);
        this.x = bw1Var;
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
