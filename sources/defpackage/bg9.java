package defpackage;
public final class bg9 implements Runnable {
    public final byte a;
    public final eg9 b;

    public bg9(eg9 eg9Var, byte b) {
        this.a = b;
        this.b = eg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eg9 eg9Var = this.b;
        switch (b) {
            case 0:
                int i = eg9Var.a;
                fg9 fg9Var = eg9Var.w;
                if (i == 0) {
                    fg9Var.dismiss();
                    return;
                } else {
                    fg9Var.onBackPressed();
                    return;
                }
            default:
                gl.F3(eg9Var.n.d);
                return;
        }
    }
}
