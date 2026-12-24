package defpackage;
public final class bo9 implements Runnable {
    public final byte a;
    public final go9 b;

    public bo9(go9 go9Var, byte b) {
        this.a = b;
        this.b = go9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        go9 go9Var = this.b;
        switch (b) {
            case 0:
                go9Var.U0();
                return;
            default:
                go9Var.d2.O(true);
                bm.h3(new bo9(go9Var, (byte) 0), 150L);
                return;
        }
    }
}
