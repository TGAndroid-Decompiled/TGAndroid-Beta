package defpackage;
public final class ai9 implements Runnable {
    public final byte a;
    public final ci9 b;

    public ai9(ci9 ci9Var, byte b) {
        this.a = b;
        this.b = ci9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ci9 ci9Var = this.b;
        switch (b) {
            case 0:
                int i = ci9Var.a;
                di9 di9Var = ci9Var.w;
                if (i == 0) {
                    di9Var.dismiss();
                    return;
                } else {
                    di9Var.onBackPressed();
                    return;
                }
            default:
                pl.G3(ci9Var.n.d);
                return;
        }
    }
}
