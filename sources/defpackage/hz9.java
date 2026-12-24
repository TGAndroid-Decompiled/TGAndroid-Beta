package defpackage;
public final class hz9 implements Runnable {
    public final byte a;
    public final kz9 b;

    public hz9(kz9 kz9Var, byte b) {
        this.a = b;
        this.b = kz9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz9 kz9Var = this.b;
        switch (b) {
            case 0:
                kz9Var.c();
                return;
            default:
                kz9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(a73.h).setDuration(280L).start();
                kz9Var.c = System.currentTimeMillis();
                kz9Var.invalidate();
                try {
                    kz9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.h3(kz9Var.h, 59500L);
                return;
        }
    }
}
