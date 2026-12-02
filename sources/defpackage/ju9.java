package defpackage;
public final class ju9 implements Runnable {
    public final byte a;
    public final yc9 b;
    public final Exception c;

    public ju9(yc9 yc9Var, Exception exc, byte b) {
        this.a = b;
        this.b = yc9Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        yc9 yc9Var = this.b;
        switch (b) {
            case 0:
                ((tu9) yc9Var.b).h(exc);
                return;
            default:
                tu9 tu9Var = (tu9) yc9Var.b;
                tu9Var.m.a("recording segment interrupted in state=".concat(dn9.A(tu9Var.b0)), exc);
                int i = tu9Var.b0;
                if (i == 3) {
                    tu9Var.q();
                    return;
                } else if (i == 2) {
                    tu9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
