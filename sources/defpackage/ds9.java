package defpackage;
public final class ds9 implements Runnable {
    public final byte a;
    public final fs9 b;

    public ds9(fs9 fs9Var, byte b) {
        this.a = b;
        this.b = fs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fs9 fs9Var = this.b;
        switch (b) {
            case 0:
                int i = fs9Var.a;
                gs9 gs9Var = fs9Var.w;
                if (i == 0) {
                    gs9Var.dismiss();
                    return;
                } else {
                    gs9Var.onBackPressed();
                    return;
                }
            default:
                cn.I3(fs9Var.n.d);
                return;
        }
    }
}
