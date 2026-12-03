package defpackage;
public final class nxa implements qic {
    public final byte a;
    public final q0b b;
    public final rz4 c;

    public nxa(q0b q0bVar, rz4 rz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = rz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rz4 rz4Var = this.c;
        q0b q0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (rz4Var != null) {
                    rz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (rz4Var != null) {
                    rz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
