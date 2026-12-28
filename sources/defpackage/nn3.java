package defpackage;
public final class nn3 implements Runnable {
    public final byte a;
    public final rn3 b;

    public nn3(rn3 rn3Var, byte b) {
        this.a = b;
        this.b = rn3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rn3 rn3Var = this.b;
        switch (b) {
            case 0:
                rn3Var.X(false);
                return;
            default:
                rn3Var.O(true);
                return;
        }
    }
}
