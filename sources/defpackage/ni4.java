package defpackage;
public final class ni4 implements Runnable {
    public final byte a;
    public final pi4 b;

    public ni4(pi4 pi4Var, byte b) {
        this.a = b;
        this.b = pi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pi4 pi4Var = this.b;
        switch (b) {
            case 0:
                pi4Var.d();
                return;
            case 1:
                pi4Var.a();
                return;
            default:
                pi4Var.b(pi4Var.E);
                return;
        }
    }
}
