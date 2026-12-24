package defpackage;
public final class mk8 implements Runnable {
    public final byte a;
    public final wk8 b;

    public mk8(wk8 wk8Var, byte b) {
        this.a = b;
        this.b = wk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wk8 wk8Var = this.b;
        switch (b) {
            case 0:
                if (wk8Var.K) {
                    wk8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                wk8Var.h();
                return;
            default:
                int i = wk8.u0;
                wk8Var.h();
                return;
        }
    }
}
