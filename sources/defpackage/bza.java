package defpackage;
public final class bza implements fkc {
    public final byte a;
    public final d2b b;
    public final zz4 c;

    public bza(d2b d2bVar, zz4 zz4Var, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = zz4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zz4 zz4Var = this.c;
        d2b d2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                d2bVar.b2.setLoading(bool.booleanValue());
                if (zz4Var != null) {
                    zz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                d2bVar.b2.setLoading(bool.booleanValue());
                if (zz4Var != null) {
                    zz4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
