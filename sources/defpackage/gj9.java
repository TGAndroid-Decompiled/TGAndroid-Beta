package defpackage;
public final class gj9 implements Runnable {
    public final byte a;
    public final jj9 b;

    public gj9(jj9 jj9Var, byte b) {
        this.a = b;
        this.b = jj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jj9 jj9Var = this.b;
        switch (b) {
            case 0:
                int i = jj9Var.a;
                kj9 kj9Var = jj9Var.w;
                if (i == 0) {
                    kj9Var.dismiss();
                    return;
                } else {
                    kj9Var.onBackPressed();
                    return;
                }
            default:
                am.H3(jj9Var.n.d);
                return;
        }
    }
}
