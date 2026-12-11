package defpackage;
public final class nm3 implements Runnable {
    public final byte a;
    public final sm3 b;

    public nm3(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                sm3Var.X(false);
                return;
            default:
                sm3Var.O(true);
                return;
        }
    }
}
