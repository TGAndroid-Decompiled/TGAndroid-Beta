package defpackage;
public final class uo1 implements Runnable {
    public final byte a;
    public final t06 b;

    public uo1(t06 t06Var, byte b) {
        this.a = b;
        this.b = t06Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t06 t06Var = this.b;
        switch (b) {
            case 0:
                t06Var.s();
                return;
            case 1:
                t06Var.s();
                return;
            case 2:
                t06Var.s();
                return;
            case 3:
                m06 m06Var = t06Var.m;
                if (m06Var != null) {
                    bm.w1(m06Var.getContentView());
                    return;
                }
                return;
            case 4:
                m06 m06Var2 = t06Var.m;
                if (m06Var2 != null) {
                    bm.w1(m06Var2.getContentView());
                    return;
                }
                return;
            case 5:
                m06 m06Var3 = t06Var.m;
                if (m06Var3 != null) {
                    bm.w1(m06Var3.getContentView());
                    return;
                }
                return;
            case 6:
                t06Var.s();
                return;
            case 7:
                t06Var.s();
                return;
            default:
                t06Var.v();
                return;
        }
    }
}
