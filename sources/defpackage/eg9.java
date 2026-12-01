package defpackage;
public final class eg9 implements Runnable {
    public final byte a;
    public final hg9 b;

    public eg9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                int i = hg9Var.a;
                ig9 ig9Var = hg9Var.w;
                if (i == 0) {
                    ig9Var.dismiss();
                    return;
                } else {
                    ig9Var.onBackPressed();
                    return;
                }
            default:
                gl.F3(hg9Var.n.d);
                return;
        }
    }
}
