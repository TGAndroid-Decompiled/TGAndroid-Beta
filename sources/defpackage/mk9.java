package defpackage;
public final class mk9 implements Runnable {
    public final byte a;
    public final ok9 b;

    public mk9(ok9 ok9Var, byte b) {
        this.a = b;
        this.b = ok9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok9 ok9Var = this.b;
        switch (b) {
            case 0:
                int i = ok9Var.a;
                pk9 pk9Var = ok9Var.w;
                if (i == 0) {
                    pk9Var.dismiss();
                    return;
                } else {
                    pk9Var.onBackPressed();
                    return;
                }
            default:
                bm.H3(ok9Var.n.d);
                return;
        }
    }
}
