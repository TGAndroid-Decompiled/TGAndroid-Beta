package defpackage;
public final class d57 implements sv2 {
    public final byte a;
    public final jq b;
    public final dg6 c;
    public final qy6 d;

    public d57(jq jqVar, dg6 dg6Var, qy6 qy6Var, byte b) {
        this.a = b;
        this.b = jqVar;
        this.c = dg6Var;
        this.d = qy6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        qy6 qy6Var = this.d;
        dg6 dg6Var = this.c;
        jq jqVar = this.b;
        f57 f57Var = (f57) obj;
        switch (b) {
            case 0:
                f57Var.u(jqVar.b, (b57) jqVar.c, dg6Var, qy6Var);
                return;
            default:
                f57Var.s(jqVar.b, (b57) jqVar.c, dg6Var, qy6Var);
                return;
        }
    }
}
