package defpackage;
public final class ik9 implements Runnable {
    public final byte a;
    public final kk9 b;

    public ik9(kk9 kk9Var, byte b) {
        this.a = b;
        this.b = kk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kk9 kk9Var = this.b;
        switch (b) {
            case 0:
                int i = kk9Var.a;
                lk9 lk9Var = kk9Var.w;
                if (i == 0) {
                    lk9Var.dismiss();
                    return;
                } else {
                    lk9Var.onBackPressed();
                    return;
                }
            default:
                bm.H3(kk9Var.n.d);
                return;
        }
    }
}
