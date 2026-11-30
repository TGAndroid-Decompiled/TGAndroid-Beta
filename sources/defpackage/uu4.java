package defpackage;
public final class uu4 implements Runnable {
    public final byte a;
    public final xu4 b;

    public uu4(xu4 xu4Var, byte b) {
        this.a = b;
        this.b = xu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xu4 xu4Var = this.b;
        switch (b) {
            case 0:
                xu4Var.dismiss();
                return;
            default:
                xu4Var.F0();
                return;
        }
    }
}
