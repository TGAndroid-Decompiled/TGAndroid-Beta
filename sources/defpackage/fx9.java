package defpackage;
public final class fx9 implements Runnable {
    public final byte a;
    public final ky9 b;
    public final ln9 c;

    public fx9(ky9 ky9Var, ln9 ln9Var, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = ln9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ln9 ln9Var = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.setItemAnimator(ln9Var);
                return;
            case 1:
                ky9Var.setItemAnimator(ln9Var);
                return;
            default:
                ky9Var.setItemAnimator(ln9Var);
                return;
        }
    }
}
