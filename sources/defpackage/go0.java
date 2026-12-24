package defpackage;
public final class go0 implements Runnable {
    public final byte a;
    public final ko0 b;

    public go0(ko0 ko0Var, byte b) {
        this.a = b;
        this.b = ko0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ko0 ko0Var = this.b;
        switch (b) {
            case 0:
                ko0Var.dismiss();
                return;
            default:
                ko0Var.onBackPressed();
                return;
        }
    }
}
