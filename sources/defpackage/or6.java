package defpackage;
public final class or6 implements ve {
    public final byte a;
    public final xu6 b;

    public or6(xu6 xu6Var, byte b) {
        this.a = b;
        this.b = xu6Var;
    }

    @Override
    public final void o(df dfVar, int i) {
        byte b = this.a;
        xu6 xu6Var = this.b;
        switch (b) {
            case 0:
                xu6Var.b[xu6Var.a].d();
                xu6Var.O1(true, true);
                return;
            default:
                xu6Var.r0 = true;
                if (xu6Var.a != 0) {
                    xu6Var.a2(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
