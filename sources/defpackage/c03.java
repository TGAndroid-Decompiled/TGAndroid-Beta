package defpackage;
public final class c03 implements Runnable {
    public final byte a;
    public final nd1 b;
    public final uc1 c;

    public c03(nd1 nd1Var, uc1 uc1Var, byte b) {
        this.a = b;
        this.b = nd1Var;
        this.c = uc1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uc1 uc1Var = this.c;
        nd1 nd1Var = this.b;
        switch (b) {
            case 0:
                nd1Var.a(uc1Var);
                return;
            default:
                nd1Var.a(uc1Var);
                return;
        }
    }
}
