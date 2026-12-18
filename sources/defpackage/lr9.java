package defpackage;
public final class lr9 implements Runnable {
    public final byte a;
    public final nr9 b;

    public lr9(nr9 nr9Var, byte b) {
        this.a = b;
        this.b = nr9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nr9 nr9Var = this.b;
        switch (b) {
            case 0:
                int i = nr9Var.a;
                or9 or9Var = nr9Var.w;
                if (i == 0) {
                    or9Var.dismiss();
                    return;
                } else {
                    or9Var.onBackPressed();
                    return;
                }
            default:
                cm.H3(nr9Var.n.d);
                return;
        }
    }
}
