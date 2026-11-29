package defpackage;
public final class dg9 implements Runnable {
    public final byte a;
    public final gg9 b;

    public dg9(gg9 gg9Var, byte b) {
        this.a = b;
        this.b = gg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gg9 gg9Var = this.b;
        switch (b) {
            case 0:
                gg9Var.Z0();
                return;
            default:
                gg9Var.d2.O(true);
                hm.d3(new dg9(gg9Var, (byte) 0), 150L);
                return;
        }
    }
}
