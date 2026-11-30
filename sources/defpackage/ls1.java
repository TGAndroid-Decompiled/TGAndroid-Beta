package defpackage;
public final class ls1 implements Runnable {
    public final byte a;
    public final ms1 b;

    public ls1(ms1 ms1Var, byte b) {
        this.a = b;
        this.b = ms1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms1 ms1Var = this.b;
        switch (b) {
            case 0:
                pr1 pr1Var = ms1Var.I.a0;
                if (pr1Var != null) {
                    pr1Var.o1();
                    return;
                }
                return;
            default:
                pr1 pr1Var2 = ms1Var.I.a0;
                if (pr1Var2 != null) {
                    pr1Var2.U0 = false;
                    py1 py1Var = pr1Var2.V0;
                    if (py1Var != null) {
                        py1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
