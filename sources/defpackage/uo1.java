package defpackage;
public final class uo1 implements Runnable {
    public final byte a;
    public final v06 b;

    public uo1(v06 v06Var, byte b) {
        this.a = b;
        this.b = v06Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v06 v06Var = this.b;
        switch (b) {
            case 0:
                v06Var.s();
                return;
            case 1:
                v06Var.s();
                return;
            case 2:
                v06Var.s();
                return;
            case 3:
                o06 o06Var = v06Var.m;
                if (o06Var != null) {
                    bm.w1(o06Var.getContentView());
                    return;
                }
                return;
            case 4:
                o06 o06Var2 = v06Var.m;
                if (o06Var2 != null) {
                    bm.w1(o06Var2.getContentView());
                    return;
                }
                return;
            case 5:
                o06 o06Var3 = v06Var.m;
                if (o06Var3 != null) {
                    bm.w1(o06Var3.getContentView());
                    return;
                }
                return;
            case 6:
                v06Var.s();
                return;
            case 7:
                v06Var.s();
                return;
            default:
                v06Var.v();
                return;
        }
    }
}
