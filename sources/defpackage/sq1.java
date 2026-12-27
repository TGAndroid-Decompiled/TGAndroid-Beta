package defpackage;
public final class sq1 implements Runnable {
    public final byte a;
    public final y66 b;

    public sq1(y66 y66Var, byte b) {
        this.a = b;
        this.b = y66Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y66 y66Var = this.b;
        switch (b) {
            case 0:
                y66Var.s();
                return;
            case 1:
                y66Var.s();
                return;
            case 2:
                y66Var.I0 = false;
                Runnable runnable = y66Var.p;
                if (runnable != null) {
                    y66Var.p = null;
                    runnable.run();
                    return;
                }
                return;
            case 3:
                y66Var.s();
                return;
            case 4:
                r66 r66Var = y66Var.m;
                if (r66Var != null) {
                    an.x1(r66Var.getContentView());
                    return;
                }
                return;
            case 5:
                r66 r66Var2 = y66Var.m;
                if (r66Var2 != null) {
                    an.x1(r66Var2.getContentView());
                    return;
                }
                return;
            case 6:
                r66 r66Var3 = y66Var.m;
                if (r66Var3 != null) {
                    an.x1(r66Var3.getContentView());
                    return;
                }
                return;
            case 7:
                y66Var.s();
                return;
            case 8:
                y66Var.s();
                return;
            default:
                y66Var.v();
                return;
        }
    }
}
