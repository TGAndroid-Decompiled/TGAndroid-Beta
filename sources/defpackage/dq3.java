package defpackage;
public final class dq3 implements Runnable {
    public final byte a;
    public final kq3 b;

    public dq3(kq3 kq3Var, byte b) {
        this.a = b;
        this.b = kq3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq3 kq3Var = this.b;
        switch (b) {
            case 0:
                for (yp3 yp3Var : kq3Var.V.i0) {
                    ((xh6) yp3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                kq3Var.K();
                return;
        }
    }
}
