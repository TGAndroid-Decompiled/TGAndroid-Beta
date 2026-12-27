package defpackage;
public final class dh4 implements Runnable {
    public final byte a;
    public final qh4 b;

    public dh4(qh4 qh4Var, byte b) {
        this.a = b;
        this.b = qh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh4 qh4Var = this.b;
        switch (b) {
            case 0:
                qh4Var.C();
                return;
            default:
                qh4Var.requestLayout();
                return;
        }
    }
}
