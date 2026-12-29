package defpackage;
public final class eba implements Runnable {
    public final byte a;
    public final p00 b;

    public eba(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(((iaa) p00Var.j2).h);
                return;
            default:
                p00Var.requestFocus();
                return;
        }
    }
}
