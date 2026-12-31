package defpackage;
public final class nl3 implements Runnable {
    public final byte a;
    public final ul3 b;

    public nl3(ul3 ul3Var, byte b) {
        this.a = b;
        this.b = ul3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ul3 ul3Var = this.b;
        switch (b) {
            case 0:
                ul3Var.V.e5(false);
                return;
            default:
                ul3Var.K();
                return;
        }
    }
}
