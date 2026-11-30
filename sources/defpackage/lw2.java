package defpackage;
public final class lw2 implements Runnable {
    public final byte a;
    public final ax2 b;

    public lw2(ax2 ax2Var, byte b) {
        this.a = b;
        this.b = ax2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax2 ax2Var = this.b;
        switch (b) {
            case 0:
                ax2Var.c0 = null;
                return;
            case 1:
                ax2Var.A.g0(null);
                nz7 nz7Var = ax2Var.C;
                if (nz7Var != null) {
                    nz7Var.a();
                    ax2Var.z.removeView(ax2Var.C);
                    ax2Var.C = null;
                    return;
                }
                return;
            default:
                ax2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(t43.h).start();
                return;
        }
    }
}
