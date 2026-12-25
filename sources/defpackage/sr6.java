package defpackage;
public final class sr6 implements we {
    public final byte a;
    public final bv6 b;

    public sr6(bv6 bv6Var, byte b) {
        this.a = b;
        this.b = bv6Var;
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        bv6 bv6Var = this.b;
        switch (b) {
            case 0:
                bv6Var.b[bv6Var.a].d();
                bv6Var.O1(true, true);
                return;
            default:
                bv6Var.r0 = true;
                if (bv6Var.a != 0) {
                    bv6Var.a2(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
