package defpackage;
public final class o1b implements zmc {
    public final byte a;
    public final t4b b;
    public final b25 c;

    public o1b(t4b t4bVar, b25 b25Var, byte b) {
        this.a = b;
        this.b = t4bVar;
        this.c = b25Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        b25 b25Var = this.c;
        t4b t4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                t4bVar.b2.setLoading(bool.booleanValue());
                if (b25Var != null) {
                    b25Var.z0(bool.booleanValue());
                    return;
                }
                return;
            default:
                t4bVar.b2.setLoading(bool.booleanValue());
                if (b25Var != null) {
                    b25Var.z0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
