package defpackage;
public final class t58 implements Runnable {
    public final byte a;
    public final v58 b;

    public t58(v58 v58Var, byte b) {
        this.a = b;
        this.b = v58Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v58 v58Var = this.b;
        switch (b) {
            case 0:
                v58Var.j0();
                return;
            default:
                v58Var.i0();
                return;
        }
    }
}
