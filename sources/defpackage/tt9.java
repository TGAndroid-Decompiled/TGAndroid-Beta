package defpackage;
public final class tt9 implements Runnable {
    public final byte a;
    public final yt9 b;

    public tt9(yt9 yt9Var, byte b) {
        this.a = b;
        this.b = yt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yt9 yt9Var = this.b;
        switch (b) {
            case 0:
                yt9Var.U0();
                return;
            default:
                yt9Var.g2.O(true);
                cn.h3(new tt9(yt9Var, (byte) 0), 150L);
                return;
        }
    }
}
