package defpackage;
public final class ro0 implements Runnable {
    public final byte a;
    public final uo0 b;

    public ro0(uo0 uo0Var, byte b) {
        this.a = b;
        this.b = uo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uo0 uo0Var = this.b;
        switch (b) {
            case 0:
                uo0Var.dismiss();
                return;
            default:
                uo0Var.onBackPressed();
                return;
        }
    }
}
