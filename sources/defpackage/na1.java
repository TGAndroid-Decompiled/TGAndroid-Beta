package defpackage;
public final class na1 implements Runnable {
    public final byte a;
    public final pa1 b;

    public na1(pa1 pa1Var, byte b) {
        this.a = b;
        this.b = pa1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa1 pa1Var = this.b;
        switch (b) {
            case 0:
                pa1Var.x = false;
                pa1Var.c();
                return;
            default:
                pa1Var.a.setVisibility(4);
                return;
        }
    }
}
