package defpackage;
public final class my9 implements Runnable {
    public final byte a;
    public final py9 b;

    public my9(py9 py9Var, byte b) {
        this.a = b;
        this.b = py9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        py9 py9Var = this.b;
        switch (b) {
            case 0:
                py9Var.c();
                return;
            default:
                py9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(i63.h).setDuration(280L).start();
                py9Var.c = System.currentTimeMillis();
                py9Var.invalidate();
                try {
                    py9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                nm.i3(py9Var.h, 59500L);
                return;
        }
    }
}
