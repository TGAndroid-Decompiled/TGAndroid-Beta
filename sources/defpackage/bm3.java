package defpackage;
public final class bm3 implements Runnable {
    public final byte a;
    public final im3 b;

    public bm3(im3 im3Var, byte b) {
        this.a = b;
        this.b = im3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        im3 im3Var = this.b;
        switch (b) {
            case 0:
                for (wl3 wl3Var : im3Var.S.f0) {
                    ((l96) wl3Var.a.getLayoutManager()).u = false;
                }
                return;
            default:
                im3Var.K();
                return;
        }
    }
}
