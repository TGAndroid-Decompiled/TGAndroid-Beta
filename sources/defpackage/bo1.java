package defpackage;
public final class bo1 implements Runnable {
    public final byte a;
    public final fo1 b;

    public bo1(fo1 fo1Var, byte b) {
        this.a = b;
        this.b = fo1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fo1 fo1Var = this.b;
        switch (b) {
            case 0:
                co1 co1Var = fo1Var.o0;
                if (co1Var != null) {
                    co1Var.B0(fo1Var);
                    return;
                }
                return;
            default:
                fo1Var.requestLayout();
                return;
        }
    }
}
