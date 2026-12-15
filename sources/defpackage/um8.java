package defpackage;
public final class um8 implements Runnable {
    public final byte a;
    public final wm8 b;

    public um8(wm8 wm8Var, byte b) {
        this.a = b;
        this.b = wm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wm8 wm8Var = this.b;
        switch (b) {
            case 0:
                wm8Var.d.a(false);
                return;
            default:
                Runnable runnable = wm8Var.I;
                wm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = wm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
