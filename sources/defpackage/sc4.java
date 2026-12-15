package defpackage;
public final class sc4 implements Runnable {
    public final byte a;
    public final ed4 b;

    public sc4(ed4 ed4Var, byte b) {
        this.a = b;
        this.b = ed4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                ed4Var.C();
                return;
            default:
                ed4Var.requestLayout();
                return;
        }
    }
}
