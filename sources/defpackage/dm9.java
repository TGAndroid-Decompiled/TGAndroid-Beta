package defpackage;
public final class dm9 implements Runnable {
    public final byte a;
    public final hm9 b;

    public dm9(hm9 hm9Var, byte b) {
        this.a = b;
        this.b = hm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hm9 hm9Var = this.b;
        switch (b) {
            case 0:
                hm9Var.T0();
                return;
            default:
                hm9Var.d2.O(true);
                bm.g3(new dm9(hm9Var, (byte) 0), 150L);
                return;
        }
    }
}
