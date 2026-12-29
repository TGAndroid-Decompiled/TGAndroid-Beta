package defpackage;
public final class nr1 extends e21 {
    public final byte d;
    public final int e;
    public final pd2 f;
    public final yv1 g;

    public nr1(yv1 yv1Var, int i, pd2 pd2Var, byte b) {
        this.d = b;
        this.g = yv1Var;
        this.e = i;
        this.f = pd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    nm.i3(new xe(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    nm.i3(new xe(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    nm.i3(new xe(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        pd2 pd2Var = this.f;
        int i = this.e;
        yv1 yv1Var = this.g;
        switch (b) {
            case 0:
                yv1Var.Gc = i;
                yv1Var.Hc = 6;
                pd2Var.invalidate();
                return;
            case 1:
                yv1Var.Gc = i;
                yv1Var.Hc = 5;
                yv1Var.Jc = null;
                pd2Var.invalidate();
                return;
            default:
                yv1Var.Gc = i;
                yv1Var.Hc = 7;
                pd2Var.invalidate();
                return;
        }
    }
}
