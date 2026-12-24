package defpackage;
public final class dt9 implements Runnable {
    public final byte a;
    public final ft9 b;

    public dt9(ft9 ft9Var, byte b) {
        this.a = b;
        this.b = ft9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ft9 ft9Var = this.b;
        switch (b) {
            case 0:
                int i = ft9Var.a;
                gt9 gt9Var = ft9Var.w;
                if (i == 0) {
                    gt9Var.dismiss();
                    return;
                } else {
                    gt9Var.onBackPressed();
                    return;
                }
            default:
                cn.I3(ft9Var.n.d);
                return;
        }
    }
}
