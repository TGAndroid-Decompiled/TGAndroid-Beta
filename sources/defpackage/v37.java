package defpackage;
public final class v37 implements lv2 {
    public final byte a;
    public final xp b;
    public final ke6 c;
    public final hx6 d;

    public v37(xp xpVar, ke6 ke6Var, hx6 hx6Var, byte b) {
        this.a = b;
        this.b = xpVar;
        this.c = ke6Var;
        this.d = hx6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        hx6 hx6Var = this.d;
        ke6 ke6Var = this.c;
        xp xpVar = this.b;
        x37 x37Var = (x37) obj;
        switch (b) {
            case 0:
                x37Var.u(xpVar.b, (t37) xpVar.c, ke6Var, hx6Var);
                return;
            default:
                x37Var.s(xpVar.b, (t37) xpVar.c, ke6Var, hx6Var);
                return;
        }
    }
}
