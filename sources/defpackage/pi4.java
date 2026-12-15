package defpackage;
public final class pi4 implements Runnable {
    public final byte a;
    public final nj4 b;

    public pi4(nj4 nj4Var, byte b) {
        this.a = b;
        this.b = nj4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nj4 nj4Var = this.b;
        switch (b) {
            case 0:
                nj4Var.q0();
                return;
            default:
                nj4Var.p0();
                return;
        }
    }
}
