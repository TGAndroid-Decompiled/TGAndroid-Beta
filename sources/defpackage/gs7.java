package defpackage;
public final class gs7 implements Runnable {
    public final byte a;
    public final ls7 b;

    public gs7(ls7 ls7Var, byte b) {
        this.a = b;
        this.b = ls7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ls7 ls7Var = this.b;
        switch (b) {
            case 0:
                nm.x1(ls7Var.k1);
                return;
            default:
                nm.J3(ls7Var.l1.getEditText());
                return;
        }
    }
}
