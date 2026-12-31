package defpackage;
public final class po1 implements Runnable {
    public final byte a;
    public final wx5 b;

    public po1(wx5 wx5Var, byte b) {
        this.a = b;
        this.b = wx5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wx5 wx5Var = this.b;
        switch (b) {
            case 0:
                wx5Var.s();
                return;
            case 1:
                wx5Var.s();
                return;
            case 2:
                wx5Var.I0 = false;
                Runnable runnable = wx5Var.p;
                if (runnable != null) {
                    wx5Var.p = null;
                    runnable.run();
                    return;
                }
                return;
            case 3:
                wx5Var.s();
                return;
            case 4:
                px5 px5Var = wx5Var.m;
                if (px5Var != null) {
                    pm.x1(px5Var.getContentView());
                    return;
                }
                return;
            case 5:
                px5 px5Var2 = wx5Var.m;
                if (px5Var2 != null) {
                    pm.x1(px5Var2.getContentView());
                    return;
                }
                return;
            case 6:
                px5 px5Var3 = wx5Var.m;
                if (px5Var3 != null) {
                    pm.x1(px5Var3.getContentView());
                    return;
                }
                return;
            case 7:
                wx5Var.s();
                return;
            case 8:
                wx5Var.s();
                return;
            default:
                wx5Var.v();
                return;
        }
    }
}
