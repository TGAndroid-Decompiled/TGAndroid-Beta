package defpackage;
public final class kk8 implements Runnable {
    public final byte a;
    public final mk8 b;

    public kk8(mk8 mk8Var, byte b) {
        this.a = b;
        this.b = mk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mk8 mk8Var = this.b;
        switch (b) {
            case 0:
                mk8Var.d.a(false);
                return;
            default:
                Runnable runnable = mk8Var.I;
                mk8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = mk8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
