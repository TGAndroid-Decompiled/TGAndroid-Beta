package defpackage;
public final class o84 implements pc6 {
    public final byte a;
    public final x84 b;

    public o84(x84 x84Var, byte b) {
        this.a = b;
        this.b = x84Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        x84 x84Var = this.b;
        vm8 vm8Var = (vm8) obj;
        switch (b) {
            case 2:
                vm8Var.K(x84Var.P);
                return;
            default:
                vm8Var.C(x84Var.R);
                return;
        }
    }
}
