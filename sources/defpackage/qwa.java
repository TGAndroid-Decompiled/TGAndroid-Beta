package defpackage;
public final class qwa implements phc {
    public final byte a;
    public final tza b;
    public final vy4 c;

    public qwa(tza tzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = vy4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vy4 vy4Var = this.c;
        tza tzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                tzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                tzaVar.b2.setLoading(bool.booleanValue());
                if (vy4Var != null) {
                    vy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
