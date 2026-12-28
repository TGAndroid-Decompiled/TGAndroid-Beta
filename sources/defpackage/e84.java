package defpackage;
public final class e84 implements l59 {
    public final byte a;
    public final yd3 b;

    public e84(yd3 yd3Var, byte b) {
        this.a = b;
        this.b = yd3Var;
    }

    @Override
    public final Object mo6get() {
        byte b = this.a;
        yd3 yd3Var = this.b;
        switch (b) {
            case 0:
                return new d84((n59) yd3Var.b);
            default:
                dn4 dn4Var = (dn4) yd3Var.b;
                dn4Var.getClass();
                bia biaVar = bia.a;
                return bia.a(dn4Var);
        }
    }
}
