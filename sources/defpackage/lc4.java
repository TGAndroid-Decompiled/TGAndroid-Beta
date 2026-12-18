package defpackage;
public final class lc4 implements yj6 {
    public final byte a;
    public final vc4 b;

    public lc4(vc4 vc4Var, byte b) {
        this.a = b;
        this.b = vc4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        vc4 vc4Var = this.b;
        pv8 pv8Var = (pv8) obj;
        switch (b) {
            case 2:
                pv8Var.L(vc4Var.P);
                return;
            default:
                pv8Var.D(vc4Var.R);
                return;
        }
    }
}
