package defpackage;
public final class rm8 implements Runnable {
    public final byte a;
    public final tm8 b;

    public rm8(tm8 tm8Var, byte b) {
        this.a = b;
        this.b = tm8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tm8 tm8Var = this.b;
        switch (b) {
            case 0:
                tm8Var.d.a(false);
                return;
            default:
                Runnable runnable = tm8Var.I;
                tm8Var.I = null;
                if (runnable != null) {
                    runnable.run();
                }
                Runnable runnable2 = tm8Var.J;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                return;
        }
    }
}
