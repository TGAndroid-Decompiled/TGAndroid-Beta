package defpackage;
public final class u1b implements ubf {
    public final byte a;
    public final v4b b;
    public final g35 c;

    public u1b(v4b v4bVar, g35 g35Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = g35Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g35 g35Var = this.c;
        v4b v4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                v4bVar.e2.setLoading(bool.booleanValue());
                if (g35Var != null) {
                    g35Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                v4bVar.e2.setLoading(bool.booleanValue());
                if (g35Var != null) {
                    g35Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
