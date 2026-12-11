package defpackage;
public final class ct1 extends n17 {
    public final hw1 l;

    public ct1(hw1 hw1Var, fs1 fs1Var, is1 is1Var) {
        super(fs1Var, is1Var);
        this.l = hw1Var;
    }

    @Override
    public final void e(int i) {
        if (this.l.tb) {
            if (i == 0) {
                i = 1;
            } else if (i == 1) {
                i = 0;
            }
        }
        this.b = i;
    }
}
