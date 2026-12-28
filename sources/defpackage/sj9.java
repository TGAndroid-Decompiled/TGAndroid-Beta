package defpackage;
public final class sj9 implements Runnable {
    public final byte a;
    public final tj9 b;

    public sj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                int i = tj9Var.a;
                uj9 uj9Var = tj9Var.w;
                if (i == 0) {
                    uj9Var.dismiss();
                    return;
                } else {
                    uj9Var.onBackPressed();
                    return;
                }
            default:
                nm.J3(tj9Var.n.d);
                return;
        }
    }
}
