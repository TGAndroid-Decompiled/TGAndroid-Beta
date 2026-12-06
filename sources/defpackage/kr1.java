package defpackage;
public final class kr1 extends p11 {
    public final byte d;
    public final int e;
    public final qd2 f;
    public final gw1 g;

    public kr1(gw1 gw1Var, int i, qd2 qd2Var, byte b) {
        this.d = b;
        this.g = gw1Var;
        this.e = i;
        this.f = qd2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    ul.f3(new ne(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    ul.f3(new ne(this, this.e, (byte) 18), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    ul.f3(new ne(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        qd2 qd2Var = this.f;
        int i = this.e;
        gw1 gw1Var = this.g;
        switch (b) {
            case 0:
                gw1Var.uc = i;
                gw1Var.vc = 6;
                qd2Var.invalidate();
                return;
            case 1:
                gw1Var.uc = i;
                gw1Var.vc = 5;
                gw1Var.xc = null;
                qd2Var.invalidate();
                return;
            default:
                gw1Var.uc = i;
                gw1Var.vc = 7;
                qd2Var.invalidate();
                return;
        }
    }
}
