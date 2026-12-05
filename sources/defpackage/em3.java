package defpackage;
public final class em3 implements Runnable {
    public final byte a;
    public final jm3 b;

    public em3(jm3 jm3Var, byte b) {
        this.a = b;
        this.b = jm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jm3 jm3Var = this.b;
        switch (b) {
            case 0:
                jm3Var.X(false);
                return;
            default:
                jm3Var.O(true);
                return;
        }
    }
}
