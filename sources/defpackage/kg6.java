package defpackage;
public final class kg6 implements fe {
    public final byte a;
    public final rj6 b;

    public kg6(rj6 rj6Var, byte b) {
        this.a = b;
        this.b = rj6Var;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        rj6 rj6Var = this.b;
        switch (b) {
            case 0:
                rj6Var.b[rj6Var.a].d();
                rj6Var.y1(true, true);
                return;
            default:
                rj6Var.m0 = true;
                if (rj6Var.a != 0) {
                    rj6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
