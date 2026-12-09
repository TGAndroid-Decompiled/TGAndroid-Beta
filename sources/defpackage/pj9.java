package defpackage;
public final class pj9 implements Runnable {
    public final byte a;
    public final sj9 b;

    public pj9(sj9 sj9Var, byte b) {
        this.a = b;
        this.b = sj9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sj9 sj9Var = this.b;
        switch (b) {
            case 0:
                int i = sj9Var.a;
                tj9 tj9Var = sj9Var.w;
                if (i == 0) {
                    tj9Var.dismiss();
                    return;
                } else {
                    tj9Var.onBackPressed();
                    return;
                }
            default:
                bm.H3(sj9Var.n.d);
                return;
        }
    }
}
