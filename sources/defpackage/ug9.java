package defpackage;
public final class ug9 implements Runnable {
    public final byte a;
    public final wg9 b;

    public ug9(wg9 wg9Var, byte b) {
        this.a = b;
        this.b = wg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg9 wg9Var = this.b;
        switch (b) {
            case 0:
                int i = wg9Var.a;
                xg9 xg9Var = wg9Var.w;
                if (i == 0) {
                    xg9Var.dismiss();
                    return;
                } else {
                    xg9Var.onBackPressed();
                    return;
                }
            default:
                ol.F3(wg9Var.n.d);
                return;
        }
    }
}
