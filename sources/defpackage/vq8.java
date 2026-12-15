package defpackage;
public final class vq8 implements Runnable {
    public final byte a;
    public final dr8 b;

    public vq8(dr8 dr8Var, boolean z) {
        this.a = (byte) 0;
        this.b = dr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vq8(dr8Var, (byte) 3));
                yd2 yd2Var = dr8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = dr8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = dr8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    dr8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                dr8Var.b(false);
                return;
            case 2:
                dr8Var.b(false);
                return;
            default:
                dr8Var.c();
                return;
        }
    }

    public vq8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }
}
