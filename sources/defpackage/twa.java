package defpackage;
public final class twa implements shc {
    public final byte a;
    public final wza b;
    public final wy4 c;

    public twa(wza wzaVar, wy4 wy4Var, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = wy4Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        wy4 wy4Var = this.c;
        wza wzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                wzaVar.b2.setLoading(bool.booleanValue());
                if (wy4Var != null) {
                    wy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
            default:
                wzaVar.b2.setLoading(bool.booleanValue());
                if (wy4Var != null) {
                    wy4Var.A0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
