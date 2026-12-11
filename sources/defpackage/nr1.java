package defpackage;
public final class nr1 extends u11 {
    public final byte d;
    public final int e;
    public final td2 f;
    public final hw1 g;

    public nr1(hw1 hw1Var, int i, td2 td2Var, byte b) {
        this.d = b;
        this.g = hw1Var;
        this.e = i;
        this.f = td2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    am.g3(new ae(this, this.e, (byte) 17), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    am.g3(new ae(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    am.g3(new ae(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        td2 td2Var = this.f;
        int i = this.e;
        hw1 hw1Var = this.g;
        switch (b) {
            case 0:
                hw1Var.yc = i;
                hw1Var.zc = 6;
                td2Var.invalidate();
                return;
            case 1:
                hw1Var.yc = i;
                hw1Var.zc = 5;
                hw1Var.Bc = null;
                td2Var.invalidate();
                return;
            default:
                hw1Var.yc = i;
                hw1Var.zc = 7;
                td2Var.invalidate();
                return;
        }
    }
}
