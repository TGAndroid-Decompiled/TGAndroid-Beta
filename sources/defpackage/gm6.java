package defpackage;
public final class gm6 implements vd {
    public final byte a;
    public final rm6 b;

    public gm6(rm6 rm6Var, byte b) {
        this.a = b;
        this.b = rm6Var;
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        rm6 rm6Var = this.b;
        switch (b) {
            case 0:
                rm6Var.c(true);
                rm6Var.v0.K1(0, true, null, true);
                return;
            default:
                rm6Var.v0.K1(0, true, null, true);
                return;
        }
    }
}
