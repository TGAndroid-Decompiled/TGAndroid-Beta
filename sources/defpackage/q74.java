package defpackage;
public final class q74 implements fb6 {
    public final byte a;
    public final z74 b;

    public q74(z74 z74Var, byte b) {
        this.a = b;
        this.b = z74Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        z74 z74Var = this.b;
        pk8 pk8Var = (pk8) obj;
        switch (b) {
            case 2:
                pk8Var.K(z74Var.P);
                return;
            default:
                pk8Var.C(z74Var.R);
                return;
        }
    }
}
