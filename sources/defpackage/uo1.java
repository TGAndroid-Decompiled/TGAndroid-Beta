package defpackage;
public final class uo1 implements Runnable {
    public final byte a;
    public final s06 b;

    public uo1(s06 s06Var, byte b) {
        this.a = b;
        this.b = s06Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s06 s06Var = this.b;
        switch (b) {
            case 0:
                s06Var.s();
                return;
            case 1:
                s06Var.s();
                return;
            case 2:
                s06Var.s();
                return;
            case 3:
                l06 l06Var = s06Var.m;
                if (l06Var != null) {
                    bm.w1(l06Var.getContentView());
                    return;
                }
                return;
            case 4:
                l06 l06Var2 = s06Var.m;
                if (l06Var2 != null) {
                    bm.w1(l06Var2.getContentView());
                    return;
                }
                return;
            case 5:
                l06 l06Var3 = s06Var.m;
                if (l06Var3 != null) {
                    bm.w1(l06Var3.getContentView());
                    return;
                }
                return;
            case 6:
                s06Var.s();
                return;
            case 7:
                s06Var.s();
                return;
            default:
                s06Var.v();
                return;
        }
    }
}
