package defpackage;
public final class p74 implements fb6 {
    public final byte a;
    public final y74 b;

    public p74(y74 y74Var, byte b) {
        this.a = b;
        this.b = y74Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        y74 y74Var = this.b;
        nk8 nk8Var = (nk8) obj;
        switch (b) {
            case 2:
                nk8Var.K(y74Var.P);
                return;
            default:
                nk8Var.C(y74Var.R);
                return;
        }
    }
}
