package defpackage;
public final class cj6 implements td {
    public final byte a;
    public final im6 b;

    public cj6(im6 im6Var, byte b) {
        this.a = b;
        this.b = im6Var;
    }

    @Override
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        im6 im6Var = this.b;
        switch (b) {
            case 0:
                im6Var.b[im6Var.a].d();
                im6Var.y1(true, true);
                return;
            default:
                im6Var.m0 = true;
                if (im6Var.a != 0) {
                    im6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
