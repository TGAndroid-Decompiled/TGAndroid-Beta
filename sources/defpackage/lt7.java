package defpackage;
public final class lt7 implements Runnable {
    public final byte a;
    public final qt7 b;

    public lt7(qt7 qt7Var, byte b) {
        this.a = b;
        this.b = qt7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt7 qt7Var = this.b;
        switch (b) {
            case 0:
                nm.x1(qt7Var.k1);
                return;
            default:
                nm.J3(qt7Var.l1.getEditText());
                return;
        }
    }
}
