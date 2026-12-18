package defpackage;
public final class fs1 extends k21 {
    public final byte d;
    public final int e;
    public final bf2 f;
    public final zw1 g;

    public fs1(zw1 zw1Var, int i, bf2 bf2Var, byte b) {
        this.d = b;
        this.g = zw1Var;
        this.e = i;
        this.f = bf2Var;
    }

    @Override
    public final void c(boolean z) {
        switch (this.d) {
            case 0:
                if (!z) {
                    cm.g3(new ce(this, this.e, (byte) 16), 240L);
                    return;
                }
                return;
            case 1:
                if (!z) {
                    cm.g3(new ce(this, this.e, (byte) 19), 240L);
                    return;
                }
                return;
            default:
                if (!z) {
                    cm.g3(new ce(this, this.e, (byte) 20), 240L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void d() {
        byte b = this.d;
        bf2 bf2Var = this.f;
        int i = this.e;
        zw1 zw1Var = this.g;
        switch (b) {
            case 0:
                zw1Var.Bc = i;
                zw1Var.Cc = 6;
                bf2Var.invalidate();
                return;
            case 1:
                zw1Var.Bc = i;
                zw1Var.Cc = 5;
                zw1Var.Ec = null;
                bf2Var.invalidate();
                return;
            default:
                zw1Var.Bc = i;
                zw1Var.Cc = 7;
                bf2Var.invalidate();
                return;
        }
    }
}
