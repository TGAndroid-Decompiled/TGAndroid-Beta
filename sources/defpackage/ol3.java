package defpackage;
public final class ol3 implements Runnable {
    public final byte a;
    public final tl3 b;

    public ol3(tl3 tl3Var, byte b) {
        this.a = b;
        this.b = tl3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tl3 tl3Var = this.b;
        switch (b) {
            case 0:
                tl3Var.X(false);
                return;
            default:
                tl3Var.O(true);
                return;
        }
    }
}
