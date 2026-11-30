package defpackage;
public final class ug6 implements fd {
    public final byte a;
    public final ak6 b;

    public ug6(ak6 ak6Var, byte b) {
        this.a = b;
        this.b = ak6Var;
    }

    @Override
    public final void u(id idVar, int i) {
        byte b = this.a;
        ak6 ak6Var = this.b;
        switch (b) {
            case 0:
                ak6Var.b[ak6Var.a].d();
                ak6Var.x1(true, true);
                return;
            default:
                ak6Var.m0 = true;
                if (ak6Var.a != 0) {
                    ak6Var.I1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
