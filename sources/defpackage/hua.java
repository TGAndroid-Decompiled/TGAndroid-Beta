package defpackage;
public final class hua implements gfc {
    public final byte a;
    public final kxa b;
    public final ex4 c;

    public hua(kxa kxaVar, ex4 ex4Var, byte b) {
        this.a = b;
        this.b = kxaVar;
        this.c = ex4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ex4 ex4Var = this.c;
        kxa kxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                kxaVar.f2.setLoading(bool.booleanValue());
                if (ex4Var != null) {
                    ex4Var.G0(bool.booleanValue());
                    return;
                }
                return;
            default:
                kxaVar.f2.setLoading(bool.booleanValue());
                if (ex4Var != null) {
                    ex4Var.G0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
