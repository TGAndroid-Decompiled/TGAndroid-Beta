package defpackage;
public final class dt9 implements Runnable {
    public final byte a;
    public final ht9 b;

    public dt9(ht9 ht9Var, byte b) {
        this.a = b;
        this.b = ht9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ht9 ht9Var = this.b;
        switch (b) {
            case 0:
                ht9Var.T0();
                return;
            default:
                ht9Var.g2.O(true);
                cm.g3(new dt9(ht9Var, (byte) 0), 150L);
                return;
        }
    }
}
