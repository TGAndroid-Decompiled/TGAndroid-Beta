package defpackage;
public final class ee9 implements Runnable {
    public final byte a;
    public final ge9 b;

    public ee9(ge9 ge9Var, byte b) {
        this.a = b;
        this.b = ge9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ge9 ge9Var = this.b;
        switch (b) {
            case 0:
                int i = ge9Var.a;
                he9 he9Var = ge9Var.w;
                if (i == 0) {
                    he9Var.dismiss();
                    return;
                } else {
                    he9Var.onBackPressed();
                    return;
                }
            default:
                hm.E3(ge9Var.n.d);
                return;
        }
    }
}
