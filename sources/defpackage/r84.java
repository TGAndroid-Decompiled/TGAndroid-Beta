package defpackage;
public final class r84 implements td6 {
    public final byte a;
    public final a94 b;

    public r84(a94 a94Var, byte b) {
        this.a = b;
        this.b = a94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        a94 a94Var = this.b;
        sn8 sn8Var = (sn8) obj;
        switch (b) {
            case 2:
                sn8Var.K(a94Var.P);
                return;
            default:
                sn8Var.C(a94Var.R);
                return;
        }
    }
}
