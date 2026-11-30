package defpackage;
public final class b17 implements xt2 {
    public final byte a;
    public final kp b;
    public final nb6 c;
    public final nu6 d;

    public b17(kp kpVar, nb6 nb6Var, nu6 nu6Var, byte b) {
        this.a = b;
        this.b = kpVar;
        this.c = nb6Var;
        this.d = nu6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        nu6 nu6Var = this.d;
        nb6 nb6Var = this.c;
        kp kpVar = this.b;
        d17 d17Var = (d17) obj;
        switch (b) {
            case 0:
                d17Var.u(kpVar.b, (z07) kpVar.c, nb6Var, nu6Var);
                return;
            default:
                d17Var.s(kpVar.b, (z07) kpVar.c, nb6Var, nu6Var);
                return;
        }
    }
}
