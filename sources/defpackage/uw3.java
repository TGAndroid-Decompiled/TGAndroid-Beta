package defpackage;
public final class uw3 implements Runnable {
    public final byte a;
    public final ax3 b;

    public uw3(ax3 ax3Var, byte b) {
        this.a = b;
        this.b = ax3Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax3 ax3Var = this.b;
        switch (b) {
            case 0:
                ax3Var.b();
                return;
            case 1:
                ax3Var.e = false;
                xw3 xw3Var = ax3Var.s;
                if (xw3Var != null) {
                    xw3Var.a(true);
                    ax3Var.s = null;
                }
                zw3 zw3Var = ax3Var.n;
                if (zw3Var != null) {
                    zw3Var.a();
                }
                ax3Var.c = false;
                ax3Var.d();
                return;
            default:
                if (ax3Var.c && ax3Var.r != null) {
                    ax3Var.n.b(2131624012, 3500, uo6.N0("VideoConvertFail"));
                    ax3Var.c = false;
                    ax3Var.d();
                    return;
                }
                return;
        }
    }
}
