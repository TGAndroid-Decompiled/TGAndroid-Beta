package defpackage;
public final class gva implements yjf {
    public final byte a;
    public final zxa b;
    public final q05 c;

    public gva(zxa zxaVar, q05 q05Var, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = q05Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        q05 q05Var = this.c;
        zxa zxaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zxaVar.e2.setLoading(bool.booleanValue());
                if (q05Var != null) {
                    q05Var.z0(bool.booleanValue());
                    return;
                }
                return;
            default:
                zxaVar.e2.setLoading(bool.booleanValue());
                if (q05Var != null) {
                    q05Var.z0(bool.booleanValue());
                    return;
                }
                return;
        }
    }
}
