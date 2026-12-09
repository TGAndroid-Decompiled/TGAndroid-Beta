package defpackage;
public final class s84 implements ud6 {
    public final byte a;
    public final b94 b;

    public s84(b94 b94Var, byte b) {
        this.a = b;
        this.b = b94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        b94 b94Var = this.b;
        co8 co8Var = (co8) obj;
        switch (b) {
            case 2:
                co8Var.K(b94Var.P);
                return;
            default:
                co8Var.C(b94Var.R);
                return;
        }
    }
}
