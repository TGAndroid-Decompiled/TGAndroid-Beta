package defpackage;
public final class dt9 implements Runnable {
    public final byte a;
    public final gt9 b;

    public dt9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                gt9Var.c();
                return;
            default:
                gt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q53.h).setDuration(280L).start();
                gt9Var.c = System.currentTimeMillis();
                gt9Var.invalidate();
                try {
                    gt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(gt9Var.h, 59500L);
                return;
        }
    }
}
