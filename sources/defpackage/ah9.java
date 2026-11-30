package defpackage;
public final class ah9 implements Runnable {
    public final byte a;
    public final dh9 b;

    public ah9(dh9 dh9Var, byte b) {
        this.a = b;
        this.b = dh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dh9 dh9Var = this.b;
        switch (b) {
            case 0:
                dh9Var.Z0();
                return;
            default:
                dh9Var.d2.O(true);
                hl.e3(new ah9(dh9Var, (byte) 0), 150L);
                return;
        }
    }
}
