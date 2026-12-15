package defpackage;
public final class kx9 implements Runnable {
    public final byte a;
    public final nx9 b;

    public kx9(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.c();
                return;
            default:
                nx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                nx9Var.c = System.currentTimeMillis();
                nx9Var.invalidate();
                try {
                    nx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(nx9Var.h, 59500L);
                return;
        }
    }
}
