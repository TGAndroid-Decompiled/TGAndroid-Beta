package defpackage;
public final class db1 implements Runnable {
    public final byte a;
    public final fb1 b;

    public db1(fb1 fb1Var, byte b) {
        this.a = b;
        this.b = fb1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fb1 fb1Var = this.b;
        switch (b) {
            case 0:
                fb1Var.x = false;
                fb1Var.c();
                return;
            default:
                fb1Var.a.setVisibility(4);
                return;
        }
    }
}
