package defpackage;
public final class ru1 extends r97 {
    public final yx1 l;

    public ru1(yx1 yx1Var, vt1 vt1Var, yt1 yt1Var) {
        super(vt1Var, yt1Var);
        this.l = yx1Var;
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
