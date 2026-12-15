package defpackage;
public final class e92 implements Runnable {
    public final byte a;
    public final ax3 b;

    public e92(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                zw3 zw3Var = ax3Var.d;
                zw3Var.requestFocus();
                bm.H3(zw3Var);
                return;
            default:
                bm.w1(ax3Var.d);
                return;
        }
    }
}
