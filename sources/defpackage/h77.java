package defpackage;
public final class h77 implements cw2 {
    public final byte a;
    public final kq b;
    public final qh6 c;
    public final t07 d;

    public h77(kq kqVar, qh6 qh6Var, t07 t07Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = qh6Var;
        this.d = t07Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        t07 t07Var = this.d;
        qh6 qh6Var = this.c;
        kq kqVar = this.b;
        j77 j77Var = (j77) obj;
        switch (b) {
            case 0:
                j77Var.u(kqVar.b, (f77) kqVar.c, qh6Var, t07Var);
                return;
            default:
                j77Var.s(kqVar.b, (f77) kqVar.c, qh6Var, t07Var);
                return;
        }
    }
}
