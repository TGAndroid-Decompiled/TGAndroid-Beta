package defpackage;
public final class kza implements mkc {
    public final byte a;
    public final m2b b;
    public final f05 c;

    public kza(m2b m2bVar, f05 f05Var, byte b) {
        this.a = b;
        this.b = m2bVar;
        this.c = f05Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        f05 f05Var = this.c;
        m2b m2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                m2bVar.b2.setLoading(bool.booleanValue());
                if (f05Var != null) {
                    f05Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                m2bVar.b2.setLoading(bool.booleanValue());
                if (f05Var != null) {
                    f05Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
