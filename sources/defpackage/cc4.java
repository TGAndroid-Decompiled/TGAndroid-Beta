package defpackage;
public final class cc4 implements Runnable {
    public final byte a;
    public final oc4 b;

    public cc4(oc4 oc4Var, byte b) {
        this.a = b;
        this.b = oc4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oc4 oc4Var = this.b;
        switch (b) {
            case 0:
                oc4Var.C();
                return;
            default:
                oc4Var.requestLayout();
                return;
        }
    }
}
