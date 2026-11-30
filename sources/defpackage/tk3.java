package defpackage;
public final class tk3 implements Runnable {
    public final byte a;
    public final yk3 b;

    public tk3(yk3 yk3Var, byte b) {
        this.a = b;
        this.b = yk3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yk3 yk3Var = this.b;
        switch (b) {
            case 0:
                yk3Var.X(false);
                return;
            default:
                yk3Var.O(true);
                return;
        }
    }
}
