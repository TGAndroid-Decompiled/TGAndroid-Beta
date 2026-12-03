package defpackage;
public final class vg9 implements Runnable {
    public final byte a;
    public final xg9 b;

    public vg9(xg9 xg9Var, byte b) {
        this.a = b;
        this.b = xg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg9 xg9Var = this.b;
        switch (b) {
            case 0:
                int i = xg9Var.a;
                yg9 yg9Var = xg9Var.w;
                if (i == 0) {
                    yg9Var.dismiss();
                    return;
                } else {
                    yg9Var.onBackPressed();
                    return;
                }
            default:
                pl.G3(xg9Var.n.d);
                return;
        }
    }
}
