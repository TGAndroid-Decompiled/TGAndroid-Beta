package defpackage;
public final class f47 implements kv2 {
    public final byte a;
    public final xp b;
    public final ue6 c;
    public final rx6 d;

    public f47(xp xpVar, ue6 ue6Var, rx6 rx6Var, byte b) {
        this.a = b;
        this.b = xpVar;
        this.c = ue6Var;
        this.d = rx6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        rx6 rx6Var = this.d;
        ue6 ue6Var = this.c;
        xp xpVar = this.b;
        h47 h47Var = (h47) obj;
        switch (b) {
            case 0:
                h47Var.u(xpVar.b, (d47) xpVar.c, ue6Var, rx6Var);
                return;
            default:
                h47Var.s(xpVar.b, (d47) xpVar.c, ue6Var, rx6Var);
                return;
        }
    }
}
