package defpackage;
public final class ht9 implements Runnable {
    public final byte a;
    public final kt9 b;

    public ht9(kt9 kt9Var, byte b) {
        this.a = b;
        this.b = kt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt9 kt9Var = this.b;
        switch (b) {
            case 0:
                kt9Var.c();
                return;
            default:
                kt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q53.h).setDuration(280L).start();
                kt9Var.c = System.currentTimeMillis();
                kt9Var.invalidate();
                try {
                    kt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(kt9Var.h, 59500L);
                return;
        }
    }
}
