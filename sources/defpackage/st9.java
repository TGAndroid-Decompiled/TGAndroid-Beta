package defpackage;
public final class st9 implements Runnable {
    public final byte a;
    public final wm8 b;
    public final Exception c;

    public st9(wm8 wm8Var, Exception exc, byte b) {
        this.a = b;
        this.b = wm8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                ((cu9) wm8Var.b).h(exc);
                return;
            default:
                cu9 cu9Var = (cu9) wm8Var.b;
                cu9Var.m.a("recording segment interrupted in state=".concat(mm9.A(cu9Var.b0)), exc);
                int i = cu9Var.b0;
                if (i == 3) {
                    cu9Var.q();
                    return;
                } else if (i == 2) {
                    cu9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
