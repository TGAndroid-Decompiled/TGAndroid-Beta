package defpackage;
public final class g0b implements glc {
    public final byte a;
    public final h3b b;
    public final j15 c;

    public g0b(h3b h3bVar, j15 j15Var, byte b) {
        this.a = b;
        this.b = h3bVar;
        this.c = j15Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        j15 j15Var = this.c;
        h3b h3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                h3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                h3bVar.b2.setLoading(bool.booleanValue());
                if (j15Var != null) {
                    j15Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
