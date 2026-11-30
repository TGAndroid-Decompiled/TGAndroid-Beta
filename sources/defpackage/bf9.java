package defpackage;
public final class bf9 implements Runnable {
    public final byte a;
    public final df9 b;

    public bf9(df9 df9Var, byte b) {
        this.a = b;
        this.b = df9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df9 df9Var = this.b;
        switch (b) {
            case 0:
                int i = df9Var.a;
                ef9 ef9Var = df9Var.w;
                if (i == 0) {
                    ef9Var.dismiss();
                    return;
                } else {
                    ef9Var.onBackPressed();
                    return;
                }
            default:
                hl.F3(df9Var.n.d);
                return;
        }
    }
}
