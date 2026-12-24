package defpackage;
public final class jm9 implements Runnable {
    public final byte a;
    public final lm9 b;

    public jm9(lm9 lm9Var, byte b) {
        this.a = b;
        this.b = lm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lm9 lm9Var = this.b;
        switch (b) {
            case 0:
                int i = lm9Var.a;
                mm9 mm9Var = lm9Var.w;
                if (i == 0) {
                    mm9Var.dismiss();
                    return;
                } else {
                    mm9Var.onBackPressed();
                    return;
                }
            default:
                bm.I3(lm9Var.n.d);
                return;
        }
    }
}
