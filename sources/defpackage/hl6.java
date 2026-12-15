package defpackage;
public final class hl6 implements vd {
    public final byte a;
    public final no6 b;

    public hl6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.b[no6Var.a].d();
                no6Var.z1(true, true);
                return;
            default:
                no6Var.o0 = true;
                if (no6Var.a != 0) {
                    no6Var.L1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
