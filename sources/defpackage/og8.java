package defpackage;
public final class og8 implements we {
    public final byte a;
    public final sg8 b;

    public og8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.c(true);
                sg8Var.U.V1(null, 0, true);
                return;
            default:
                sg8Var.c(true);
                sg8Var.U.finishFragment();
                return;
        }
    }
}
