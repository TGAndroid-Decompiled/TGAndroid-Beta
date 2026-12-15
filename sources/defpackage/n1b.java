package defpackage;
public final class n1b implements xmc {
    public final byte a;
    public final s4b b;
    public final a25 c;

    public n1b(s4b s4bVar, a25 a25Var, byte b) {
        this.a = b;
        this.b = s4bVar;
        this.c = a25Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a25 a25Var = this.c;
        s4b s4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                s4bVar.b2.setLoading(bool.booleanValue());
                if (a25Var != null) {
                    a25Var.z0(bool.booleanValue());
                    return;
                }
                return;
            default:
                s4bVar.b2.setLoading(bool.booleanValue());
                if (a25Var != null) {
                    a25Var.z0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
