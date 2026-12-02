package defpackage;
public final class u37 implements kv2 {
    public final byte a;
    public final wp b;
    public final je6 c;
    public final gx6 d;

    public u37(wp wpVar, je6 je6Var, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = wpVar;
        this.c = je6Var;
        this.d = gx6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        gx6 gx6Var = this.d;
        je6 je6Var = this.c;
        wp wpVar = this.b;
        w37 w37Var = (w37) obj;
        switch (b) {
            case 0:
                w37Var.u(wpVar.b, (s37) wpVar.c, je6Var, gx6Var);
                return;
            default:
                w37Var.s(wpVar.b, (s37) wpVar.c, je6Var, gx6Var);
                return;
        }
    }
}
