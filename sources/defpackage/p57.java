package defpackage;
public final class p57 implements uv2 {
    public final byte a;
    public final jq b;
    public final eg6 c;
    public final cz6 d;

    public p57(jq jqVar, eg6 eg6Var, cz6 cz6Var, byte b) {
        this.a = b;
        this.b = jqVar;
        this.c = eg6Var;
        this.d = cz6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        cz6 cz6Var = this.d;
        eg6 eg6Var = this.c;
        jq jqVar = this.b;
        r57 r57Var = (r57) obj;
        switch (b) {
            case 0:
                r57Var.u(jqVar.b, (n57) jqVar.c, eg6Var, cz6Var);
                return;
            default:
                r57Var.s(jqVar.b, (n57) jqVar.c, eg6Var, cz6Var);
                return;
        }
    }
}
