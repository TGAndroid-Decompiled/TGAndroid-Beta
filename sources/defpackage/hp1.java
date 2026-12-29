package defpackage;
public final class hp1 implements Runnable {
    public final byte a;
    public final h16 b;

    public hp1(h16 h16Var, byte b) {
        this.a = b;
        this.b = h16Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h16 h16Var = this.b;
        switch (b) {
            case 0:
                h16Var.s();
                return;
            case 1:
                h16Var.s();
                return;
            case 2:
                h16Var.I0 = false;
                Runnable runnable = h16Var.p;
                if (runnable != null) {
                    h16Var.p = null;
                    runnable.run();
                    return;
                }
                return;
            case 3:
                h16Var.s();
                return;
            case 4:
                a16 a16Var = h16Var.m;
                if (a16Var != null) {
                    nm.x1(a16Var.getContentView());
                    return;
                }
                return;
            case 5:
                a16 a16Var2 = h16Var.m;
                if (a16Var2 != null) {
                    nm.x1(a16Var2.getContentView());
                    return;
                }
                return;
            case 6:
                a16 a16Var3 = h16Var.m;
                if (a16Var3 != null) {
                    nm.x1(a16Var3.getContentView());
                    return;
                }
                return;
            case 7:
                h16Var.s();
                return;
            case 8:
                h16Var.s();
                return;
            default:
                h16Var.v();
                return;
        }
    }
}
