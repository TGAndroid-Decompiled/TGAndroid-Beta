package defpackage;
public final class u74 implements mb6 {
    public final byte a;
    public final e84 b;

    public u74(e84 e84Var, byte b) {
        this.a = b;
        this.b = e84Var;
    }

    @Override
    public final void invoke(Object obj) {
        byte b = this.a;
        e84 e84Var = this.b;
        ll8 ll8Var = (ll8) obj;
        switch (b) {
            case 2:
                ll8Var.L(e84Var.P);
                return;
            default:
                ll8Var.C(e84Var.R);
                return;
        }
    }
}
