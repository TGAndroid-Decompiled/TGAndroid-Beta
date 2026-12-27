package defpackage;
public final class st2 extends ut2 {
    public final byte f;
    public final wt2 h;

    public st2(wt2 wt2Var, byte b) {
        super(wt2Var);
        this.f = b;
        this.h = wt2Var;
    }

    @Override
    public final Object a(int i) {
        byte b = this.f;
        wt2 wt2Var = this.h;
        switch (b) {
            case 0:
                return wt2Var.g(i);
            case 1:
                return new vt2(wt2Var, i);
            default:
                return wt2Var.l(i);
        }
    }
}
