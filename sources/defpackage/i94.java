package defpackage;
public final class i94 implements se6 {
    public final byte a;
    public final r94 b;

    public i94(r94 r94Var, byte b) {
        this.a = b;
        this.b = r94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        r94 r94Var = this.b;
        wo8 wo8Var = (wo8) obj;
        switch (b) {
            case 2:
                wo8Var.K(r94Var.P);
                return;
            default:
                wo8Var.C(r94Var.R);
                return;
        }
    }
}
