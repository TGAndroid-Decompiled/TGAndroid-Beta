package defpackage;
public final class f94 implements gf6 {
    public final byte a;
    public final o94 b;

    public f94(o94 o94Var, byte b) {
        this.a = b;
        this.b = o94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        o94 o94Var = this.b;
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 2:
                oq8Var.K(o94Var.P);
                return;
            default:
                oq8Var.C(o94Var.R);
                return;
        }
    }
}
