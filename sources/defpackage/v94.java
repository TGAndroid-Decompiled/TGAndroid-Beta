package defpackage;
public final class v94 implements af6 {
    public final byte a;
    public final fa4 b;

    public v94(fa4 fa4Var, byte b) {
        this.a = b;
        this.b = fa4Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        fa4 fa4Var = this.b;
        fq8 fq8Var = (fq8) obj;
        switch (b) {
            case 2:
                fq8Var.L(fa4Var.P);
                return;
            default:
                fq8Var.D(fa4Var.R);
                return;
        }
    }
}
