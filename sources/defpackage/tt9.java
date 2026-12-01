package defpackage;
public final class tt9 implements Runnable {
    public final byte a;
    public final xm8 b;
    public final Exception c;

    public tt9(xm8 xm8Var, Exception exc, byte b) {
        this.a = b;
        this.b = xm8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xm8 xm8Var = this.b;
        switch (b) {
            case 0:
                ((du9) xm8Var.b).h(exc);
                return;
            default:
                du9 du9Var = (du9) xm8Var.b;
                du9Var.m.a("recording segment interrupted in state=".concat(nm9.A(du9Var.b0)), exc);
                int i = du9Var.b0;
                if (i == 3) {
                    du9Var.q();
                    return;
                } else if (i == 2) {
                    du9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
