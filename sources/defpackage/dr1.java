package defpackage;
public final class dr1 extends l11 {
    public final byte d;
    public final int e;
    public final bd2 f;
    public final zv1 g;

    public dr1(zv1 zv1Var, int i, bd2 bd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.f = bd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    hm.d3(new ze(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    hm.d3(new ze(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    hm.d3(new ze(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        bd2 bd2Var = this.f;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.oc = i;
                zv1Var.pc = 6;
                bd2Var.invalidate();
                return;
            case 1:
                zv1Var.oc = i;
                zv1Var.pc = 5;
                zv1Var.rc = null;
                bd2Var.invalidate();
                return;
            default:
                zv1Var.oc = i;
                zv1Var.pc = 7;
                bd2Var.invalidate();
                return;
        }
    }
}
