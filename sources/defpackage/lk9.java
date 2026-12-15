package defpackage;
public final class lk9 implements Runnable {
    public final byte a;
    public final nk9 b;

    public lk9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                int i = nk9Var.a;
                ok9 ok9Var = nk9Var.w;
                if (i == 0) {
                    ok9Var.dismiss();
                    return;
                } else {
                    ok9Var.onBackPressed();
                    return;
                }
            default:
                bm.H3(nk9Var.n.d);
                return;
        }
    }
}
