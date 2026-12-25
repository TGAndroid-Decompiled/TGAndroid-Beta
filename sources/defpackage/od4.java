package defpackage;
public final class od4 implements fl6 {
    public final byte a;
    public final yd4 b;

    public od4(yd4 yd4Var, byte b) {
        this.a = b;
        this.b = yd4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        yd4 yd4Var = this.b;
        cw8 cw8Var = (cw8) obj;
        switch (b) {
            case 2:
                cw8Var.L(yd4Var.P);
                return;
            default:
                cw8Var.D(yd4Var.R);
                return;
        }
    }
}
