package defpackage;
public final class ak4 implements Runnable {
    public final byte a;
    public final bk4 b;

    public ak4(bk4 bk4Var, byte b) {
        this.a = b;
        this.b = bk4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bk4 bk4Var = this.b;
        switch (b) {
            case 0:
                bk4Var.d();
                return;
            case 1:
                bk4Var.a();
                return;
            default:
                bk4Var.b(bk4Var.H);
                return;
        }
    }
}
