package defpackage;
public final class ho0 implements Runnable {
    public final byte a;
    public final lo0 b;

    public ho0(lo0 lo0Var, byte b) {
        this.a = b;
        this.b = lo0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lo0 lo0Var = this.b;
        switch (b) {
            case 0:
                lo0Var.dismiss();
                return;
            default:
                lo0Var.onBackPressed();
                return;
        }
    }
}
