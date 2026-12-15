package defpackage;
public final class k1b implements qmc {
    public final byte a;
    public final p4b b;
    public final y15 c;

    public k1b(p4b p4bVar, y15 y15Var, byte b) {
        this.a = b;
        this.b = p4bVar;
        this.c = y15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y15 y15Var = this.c;
        p4b p4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                p4bVar.b2.setLoading(bool.booleanValue());
                if (y15Var != null) {
                    y15Var.z0(bool.booleanValue());
                    return;
                }
                return;
            default:
                p4bVar.b2.setLoading(bool.booleanValue());
                if (y15Var != null) {
                    y15Var.z0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
