package defpackage;
public final class cq8 implements Runnable {
    public final byte a;
    public final kq8 b;

    public cq8(kq8 kq8Var, boolean z) {
        this.a = (byte) 0;
        this.b = kq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq8 kq8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new cq8(kq8Var, (byte) 3));
                vd2 vd2Var = kq8Var.M;
                if (vd2Var != null) {
                    vd2Var.setVisibility(0);
                    vd2 vd2Var2 = kq8Var.M;
                    vd2Var2.f6 = null;
                    vd2Var2.invalidate();
                }
                dv1 dv1Var = kq8Var.f0;
                if (dv1Var != null) {
                    bm.f3(dv1Var);
                    kq8Var.f0 = null;
                    return;
                }
                return;
            case 1:
                kq8Var.b(false);
                return;
            case 2:
                kq8Var.b(false);
                return;
            default:
                kq8Var.c();
                return;
        }
    }

    public cq8(kq8 kq8Var, byte b) {
        this.a = b;
        this.b = kq8Var;
    }
}
