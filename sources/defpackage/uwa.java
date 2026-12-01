package defpackage;
public final class uwa implements vhc {
    public final byte a;
    public final xza b;
    public final vy4 c;

    public uwa(xza xzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = vy4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vy4 vy4Var = this.c;
        xza xzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                xzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                xzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
