package defpackage;
public final class ov9 implements Runnable {
    public final byte a;
    public final mc9 b;
    public final Exception c;

    public ov9(mc9 mc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = mc9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        mc9 mc9Var = this.b;
        switch (b) {
            case 0:
                ((yv9) mc9Var.b).h(exc);
                return;
            default:
                yv9 yv9Var = (yv9) mc9Var.b;
                yv9Var.m.a("recording segment interrupted in state=".concat(io9.A(yv9Var.b0)), exc);
                int i = yv9Var.b0;
                if (i == 3) {
                    yv9Var.q();
                    return;
                } else if (i == 2) {
                    yv9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
