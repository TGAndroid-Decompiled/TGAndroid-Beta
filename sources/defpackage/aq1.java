package defpackage;
public final class aq1 implements Runnable {
    public final byte a;
    public final y56 b;

    public aq1(y56 y56Var, byte b) {
        this.a = b;
        this.b = y56Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y56 y56Var = this.b;
        switch (b) {
            case 0:
                y56Var.s();
                return;
            case 1:
                y56Var.s();
                return;
            case 2:
                y56Var.s();
                return;
            case 3:
                r56 r56Var = y56Var.m;
                if (r56Var != null) {
                    cm.w1(r56Var.getContentView());
                    return;
                }
                return;
            case 4:
                r56 r56Var2 = y56Var.m;
                if (r56Var2 != null) {
                    cm.w1(r56Var2.getContentView());
                    return;
                }
                return;
            case 5:
                r56 r56Var3 = y56Var.m;
                if (r56Var3 != null) {
                    cm.w1(r56Var3.getContentView());
                    return;
                }
                return;
            case 6:
                y56Var.s();
                return;
            case 7:
                y56Var.s();
                return;
            default:
                y56Var.v();
                return;
        }
    }
}
