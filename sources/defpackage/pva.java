package defpackage;
public final class pva implements ngc {
    public final byte a;
    public final sya b;
    public final zx4 c;

    public pva(sya syaVar, zx4 zx4Var, byte b) {
        this.a = b;
        this.b = syaVar;
        this.c = zx4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zx4 zx4Var = this.c;
        sya syaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                syaVar.f2.setLoading(bool.booleanValue());
                if (zx4Var != null) {
                    zx4Var.G0(bool.booleanValue());
                    return;
                }
                return;
            default:
                syaVar.f2.setLoading(bool.booleanValue());
                if (zx4Var != null) {
                    zx4Var.G0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
