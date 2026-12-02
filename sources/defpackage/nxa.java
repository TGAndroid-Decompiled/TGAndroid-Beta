package defpackage;
public final class nxa implements qic {
    public final byte a;
    public final q0b b;
    public final qz4 c;

    public nxa(q0b q0bVar, qz4 qz4Var, byte b) {
        this.a = b;
        this.b = q0bVar;
        this.c = qz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        qz4 qz4Var = this.c;
        q0b q0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (qz4Var != null) {
                    qz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                q0bVar.b2.setLoading(bool.booleanValue());
                if (qz4Var != null) {
                    qz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
