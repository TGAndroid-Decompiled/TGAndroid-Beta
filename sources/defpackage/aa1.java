package defpackage;
public final class aa1 implements Runnable {
    public final byte a;
    public final ca1 b;

    public aa1(ca1 ca1Var, byte b) {
        this.a = b;
        this.b = ca1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca1 ca1Var = this.b;
        switch (b) {
            case 0:
                ca1Var.x = false;
                ca1Var.c();
                return;
            default:
                ca1Var.a.setVisibility(4);
                return;
        }
    }
}
