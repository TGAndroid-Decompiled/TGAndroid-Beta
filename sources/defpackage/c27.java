package defpackage;
public final class c27 implements xt2 {
    public final byte a;
    public final kp b;
    public final rc6 c;
    public final pv6 d;

    public c27(kp kpVar, rc6 rc6Var, pv6 pv6Var, byte b) {
        this.a = b;
        this.b = kpVar;
        this.c = rc6Var;
        this.d = pv6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        pv6 pv6Var = this.d;
        rc6 rc6Var = this.c;
        kp kpVar = this.b;
        e27 e27Var = (e27) obj;
        switch (b) {
            case 0:
                e27Var.u(kpVar.b, (a27) kpVar.c, rc6Var, pv6Var);
                return;
            default:
                e27Var.s(kpVar.b, (a27) kpVar.c, rc6Var, pv6Var);
                return;
        }
    }
}
