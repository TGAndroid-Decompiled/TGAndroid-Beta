package defpackage;
public final class mxa implements pic {
    public final byte a;
    public final p0b b;
    public final pz4 c;

    public mxa(p0b p0bVar, pz4 pz4Var, byte b) {
        this.a = b;
        this.b = p0bVar;
        this.c = pz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pz4 pz4Var = this.c;
        p0b p0bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                p0bVar.b2.setLoading(bool.booleanValue());
                if (pz4Var != null) {
                    pz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                p0bVar.b2.setLoading(bool.booleanValue());
                if (pz4Var != null) {
                    pz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
