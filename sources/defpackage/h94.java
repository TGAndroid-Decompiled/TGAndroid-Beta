package defpackage;
public final class h94 implements re6 {
    public final byte a;
    public final q94 b;

    public h94(q94 q94Var, byte b) {
        this.a = b;
        this.b = q94Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        q94 q94Var = this.b;
        vo8 vo8Var = (vo8) obj;
        switch (b) {
            case 2:
                vo8Var.K(q94Var.P);
                return;
            default:
                vo8Var.C(q94Var.R);
                return;
        }
    }
}
