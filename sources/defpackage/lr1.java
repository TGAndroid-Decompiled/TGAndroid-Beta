package defpackage;
public final class lr1 extends d21 {
    public final byte d;
    public final int e;
    public final od2 f;
    public final yv1 g;

    public lr1(yv1 yv1Var, int i, od2 od2Var, byte b) {
        this.d = b;
        this.g = yv1Var;
        this.e = i;
        this.f = od2Var;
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
        od2 od2Var = this.f;
        int i = this.e;
        yv1 yv1Var = this.g;
        switch (b) {
            case 0:
                yv1Var.Gc = i;
                yv1Var.Hc = 6;
                od2Var.invalidate();
                return;
            case 1:
                yv1Var.Gc = i;
                yv1Var.Hc = 5;
                yv1Var.Jc = null;
                od2Var.invalidate();
                return;
            default:
                yv1Var.Gc = i;
                yv1Var.Hc = 7;
                od2Var.invalidate();
                return;
        }
    }
}
