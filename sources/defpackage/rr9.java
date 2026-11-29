package defpackage;
public final class rr9 implements Runnable {
    public final byte a;
    public final et8 b;
    public final Exception c;

    public rr9(et8 et8Var, Exception exc, byte b) {
        this.a = b;
        this.b = et8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        et8 et8Var = this.b;
        switch (b) {
            case 0:
                ((bs9) et8Var.b).h(exc);
                return;
            default:
                bs9 bs9Var = (bs9) et8Var.b;
                bs9Var.m.a("recording segment interrupted in state=".concat(mk9.A(bs9Var.b0)), exc);
                int i = bs9Var.b0;
                if (i == 3) {
                    bs9Var.q();
                    return;
                } else if (i == 2) {
                    bs9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
