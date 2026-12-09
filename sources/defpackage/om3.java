package defpackage;
public final class om3 implements Runnable {
    public final byte a;
    public final tm3 b;

    public om3(tm3 tm3Var, byte b) {
        this.a = b;
        this.b = tm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tm3 tm3Var = this.b;
        switch (b) {
            case 0:
                tm3Var.X(false);
                return;
            default:
                tm3Var.O(true);
                return;
        }
    }
}
