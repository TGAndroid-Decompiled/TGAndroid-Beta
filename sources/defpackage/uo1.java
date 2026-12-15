package defpackage;
public final class uo1 implements Runnable {
    public final byte a;
    public final q06 b;

    public uo1(q06 q06Var, byte b) {
        this.a = b;
        this.b = q06Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q06 q06Var = this.b;
        switch (b) {
            case 0:
                q06Var.s();
                return;
            case 1:
                q06Var.s();
                return;
            case 2:
                q06Var.s();
                return;
            case 3:
                j06 j06Var = q06Var.m;
                if (j06Var != null) {
                    bm.w1(j06Var.getContentView());
                    return;
                }
                return;
            case 4:
                j06 j06Var2 = q06Var.m;
                if (j06Var2 != null) {
                    bm.w1(j06Var2.getContentView());
                    return;
                }
                return;
            case 5:
                j06 j06Var3 = q06Var.m;
                if (j06Var3 != null) {
                    bm.w1(j06Var3.getContentView());
                    return;
                }
                return;
            case 6:
                q06Var.s();
                return;
            case 7:
                q06Var.s();
                return;
            default:
                q06Var.v();
                return;
        }
    }
}
