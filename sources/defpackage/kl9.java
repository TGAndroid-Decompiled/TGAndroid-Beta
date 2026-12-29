package defpackage;
public final class kl9 implements Runnable {
    public final byte a;
    public final ll9 b;

    public kl9(ll9 ll9Var, byte b) {
        this.a = b;
        this.b = ll9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ll9 ll9Var = this.b;
        switch (b) {
            case 0:
                int i = ll9Var.a;
                ml9 ml9Var = ll9Var.w;
                if (i == 0) {
                    ml9Var.dismiss();
                    return;
                } else {
                    ml9Var.onBackPressed();
                    return;
                }
            default:
                nm.J3(ll9Var.n.d);
                return;
        }
    }
}
