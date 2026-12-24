package defpackage;
public final class fr1 extends r11 {
    public final byte d;
    public final int e;
    public final yd2 f;
    public final zv1 g;

    public fr1(zv1 zv1Var, int i, yd2 yd2Var, byte b) {
        this.d = b;
        this.g = zv1Var;
        this.e = i;
        this.f = yd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    bm.h3(new be(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    bm.h3(new be(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    bm.h3(new be(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        yd2 yd2Var = this.f;
        int i = this.e;
        zv1 zv1Var = this.g;
        switch (b) {
            case 0:
                zv1Var.Ac = i;
                zv1Var.Bc = 6;
                yd2Var.invalidate();
                return;
            case 1:
                zv1Var.Ac = i;
                zv1Var.Bc = 5;
                zv1Var.Dc = null;
                yd2Var.invalidate();
                return;
            default:
                zv1Var.Ac = i;
                zv1Var.Bc = 7;
                yd2Var.invalidate();
                return;
        }
    }
}
