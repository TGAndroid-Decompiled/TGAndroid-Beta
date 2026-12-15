package defpackage;
public final class mx9 implements Runnable {
    public final byte a;
    public final px9 b;

    public mx9(px9 px9Var, byte b) {
        this.a = b;
        this.b = px9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        px9 px9Var = this.b;
        switch (b) {
            case 0:
                px9Var.c();
                return;
            default:
                px9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                px9Var.c = System.currentTimeMillis();
                px9Var.invalidate();
                try {
                    px9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(px9Var.h, 59500L);
                return;
        }
    }
}
