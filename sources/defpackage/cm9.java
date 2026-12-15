package defpackage;
public final class cm9 implements Runnable {
    public final byte a;
    public final gm9 b;

    public cm9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                gm9Var.T0();
                return;
            default:
                gm9Var.d2.O(true);
                bm.g3(new cm9(gm9Var, (byte) 0), 150L);
                return;
        }
    }
}
