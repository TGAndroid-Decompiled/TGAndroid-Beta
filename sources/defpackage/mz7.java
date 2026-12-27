package defpackage;
public final class mz7 implements Runnable {
    public final byte a;
    public final rz7 b;

    public mz7(rz7 rz7Var, byte b) {
        this.a = b;
        this.b = rz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rz7 rz7Var = this.b;
        switch (b) {
            case 0:
                an.x1(rz7Var.k1);
                return;
            default:
                an.J3(rz7Var.l1.getEditText());
                return;
        }
    }
}
