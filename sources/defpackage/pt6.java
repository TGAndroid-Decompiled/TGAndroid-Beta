package defpackage;
public final class pt6 implements Runnable {
    public final byte a;
    public final rt6 b;
    public final int c;

    public pt6(rt6 rt6Var, int i, byte b) {
        this.a = b;
        this.b = rt6Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rt6 rt6Var = this.b;
        switch (b) {
            case 0:
                try {
                    rt6Var.b.o(i);
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    rt6Var.b.o(i);
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    rt6Var.b.o(i);
                    return;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            default:
                try {
                    rt6Var.b.o(i);
                    return;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                    return;
                }
        }
    }
}
