package defpackage;
public final class ii8 implements Runnable {
    public final byte a;
    public final ki8 b;

    public ii8(ki8 ki8Var, byte b) {
        this.a = b;
        this.b = ki8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ki8 ki8Var = this.b;
        switch (b) {
            case 0:
                ki8Var.d.a(false);
                return;
            default:
                Runnable runnable = ki8Var.I;
                ki8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = ki8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
