package defpackage;
public final class qc4 implements Runnable {
    public final byte a;
    public final cd4 b;

    public qc4(cd4 cd4Var, byte b) {
        this.a = b;
        this.b = cd4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cd4 cd4Var = this.b;
        switch (b) {
            case 0:
                cd4Var.C();
                return;
            default:
                cd4Var.requestLayout();
                return;
        }
    }
}
