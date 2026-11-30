package defpackage;
public final class td9 implements Runnable {
    public final byte a;
    public final wd9 b;

    public td9(wd9 wd9Var, byte b) {
        this.a = b;
        this.b = wd9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd9 wd9Var = this.b;
        switch (b) {
            case 0:
                int i = wd9Var.a;
                xd9 xd9Var = wd9Var.w;
                if (i == 0) {
                    xd9Var.dismiss();
                    return;
                } else {
                    xd9Var.onBackPressed();
                    return;
                }
            default:
                gl.F3(wd9Var.n.d);
                return;
        }
    }
}
