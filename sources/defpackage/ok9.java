package defpackage;
public final class ok9 implements Runnable {
    public final byte a;
    public final qk9 b;

    public ok9(qk9 qk9Var, byte b) {
        this.a = b;
        this.b = qk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qk9 qk9Var = this.b;
        switch (b) {
            case 0:
                int i = qk9Var.a;
                rk9 rk9Var = qk9Var.w;
                if (i == 0) {
                    rk9Var.dismiss();
                    return;
                } else {
                    rk9Var.onBackPressed();
                    return;
                }
            default:
                bm.H3(qk9Var.n.d);
                return;
        }
    }
}
