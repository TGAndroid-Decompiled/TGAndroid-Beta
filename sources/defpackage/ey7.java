package defpackage;
public final class ey7 implements Runnable {
    public final byte a;
    public final jy7 b;

    public ey7(jy7 jy7Var, byte b) {
        this.a = b;
        this.b = jy7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jy7 jy7Var = this.b;
        switch (b) {
            case 0:
                cm.w1(jy7Var.k1);
                return;
            default:
                cm.H3(jy7Var.l1.getEditText());
                return;
        }
    }
}
