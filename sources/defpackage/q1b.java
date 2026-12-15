package defpackage;
public final class q1b implements cnc {
    public final byte a;
    public final v4b b;
    public final d25 c;

    public q1b(v4b v4bVar, d25 d25Var, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = d25Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        d25 d25Var = this.c;
        v4b v4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                v4bVar.b2.setLoading(bool.booleanValue());
                if (d25Var != null) {
                    d25Var.z0(bool.booleanValue());
                    return;
                }
                return;
            default:
                v4bVar.b2.setLoading(bool.booleanValue());
                if (d25Var != null) {
                    d25Var.z0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
