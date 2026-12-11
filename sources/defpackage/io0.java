package defpackage;
public final class io0 implements Runnable {
    public final byte a;
    public final mo0 b;

    public io0(mo0 mo0Var, byte b) {
        this.a = b;
        this.b = mo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo0 mo0Var = this.b;
        switch (b) {
            case 0:
                mo0Var.dismiss();
                return;
            default:
                mo0Var.onBackPressed();
                return;
        }
    }
}
