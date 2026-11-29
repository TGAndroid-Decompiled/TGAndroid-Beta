package defpackage;
public final class qua implements rfc {
    public final byte a;
    public final sxa b;
    public final ay4 c;

    public qua(sxa sxaVar, ay4 ay4Var, byte b) {
        this.a = b;
        this.b = sxaVar;
        this.c = ay4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ay4 ay4Var = this.c;
        sxa sxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                sxaVar.f2.setLoading(bool.booleanValue());
                if (ay4Var != null) {
                    ay4Var.G0(bool.booleanValue());
                    return;
                }
                return;
            default:
                sxaVar.f2.setLoading(bool.booleanValue());
                if (ay4Var != null) {
                    ay4Var.G0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
