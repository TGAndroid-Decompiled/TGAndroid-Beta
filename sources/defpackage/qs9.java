package defpackage;
public final class qs9 implements Runnable {
    public final byte a;
    public final du8 b;
    public final Exception c;

    public qs9(du8 du8Var, Exception exc, byte b) {
        this.a = b;
        this.b = du8Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        du8 du8Var = this.b;
        switch (b) {
            case 0:
                ((at9) du8Var.b).h(exc);
                return;
            default:
                at9 at9Var = (at9) du8Var.b;
                at9Var.m.a("recording segment interrupted in state=".concat(jl9.A(at9Var.b0)), exc);
                int i = at9Var.b0;
                if (i == 3) {
                    at9Var.q();
                    return;
                } else if (i == 2) {
                    at9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
