package defpackage;
public final class uq1 extends t11 {
    public final byte d;
    public final int e;
    public final hc2 f;
    public final wu1 g;

    public uq1(wu1 wu1Var, int i, hc2 hc2Var, byte b) {
        this.d = b;
        this.g = wu1Var;
        this.e = i;
        this.f = hc2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    pm.i3(new ze(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    pm.i3(new ze(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    pm.i3(new ze(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        hc2 hc2Var = this.f;
        int i = this.e;
        wu1 wu1Var = this.g;
        switch (b) {
            case 0:
                wu1Var.Gc = i;
                wu1Var.Hc = 6;
                hc2Var.invalidate();
                return;
            case 1:
                wu1Var.Gc = i;
                wu1Var.Hc = 5;
                wu1Var.Jc = null;
                hc2Var.invalidate();
                return;
            default:
                wu1Var.Gc = i;
                wu1Var.Hc = 7;
                hc2Var.invalidate();
                return;
        }
    }
}
