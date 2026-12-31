package defpackage;
public final class ns9 implements Runnable {
    public final byte a;
    public final qs9 b;

    public ns9(qs9 qs9Var, byte b) {
        this.a = b;
        this.b = qs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qs9 qs9Var = this.b;
        switch (b) {
            case 0:
                qs9Var.c();
                return;
            default:
                qs9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t43.h).setDuration(280L).start();
                qs9Var.c = System.currentTimeMillis();
                qs9Var.invalidate();
                try {
                    qs9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pm.i3(qs9Var.h, 59500L);
                return;
        }
    }
}
