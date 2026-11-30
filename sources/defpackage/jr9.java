package defpackage;
public final class jr9 implements Runnable {
    public final byte a;
    public final us8 b;
    public final Exception c;

    public jr9(us8 us8Var, Exception exc, byte b) {
        this.a = b;
        this.b = us8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        us8 us8Var = this.b;
        switch (b) {
            case 0:
                ((tr9) us8Var.b).h(exc);
                return;
            default:
                tr9 tr9Var = (tr9) us8Var.b;
                tr9Var.m.a("recording segment interrupted in state=".concat(ck9.A(tr9Var.b0)), exc);
                int i = tr9Var.b0;
                if (i == 3) {
                    tr9Var.q();
                    return;
                } else if (i == 2) {
                    tr9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
