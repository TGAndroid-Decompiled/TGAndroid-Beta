package defpackage;
public final class f94 implements pe6 {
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
        so8 so8Var = (so8) obj;
        switch (b) {
            case 2:
                so8Var.K(o94Var.P);
                return;
            default:
                so8Var.C(o94Var.R);
                return;
        }
    }
}
