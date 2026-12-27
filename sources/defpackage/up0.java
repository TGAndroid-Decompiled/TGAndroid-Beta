package defpackage;
public final class up0 implements Runnable {
    public final byte a;
    public final yp0 b;

    public up0(yp0 yp0Var, byte b) {
        this.a = b;
        this.b = yp0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yp0 yp0Var = this.b;
        switch (b) {
            case 0:
                yp0Var.dismiss();
                return;
            default:
                yp0Var.onBackPressed();
                return;
        }
    }
}
