package defpackage;
public final class gx9 implements Runnable {
    public final byte a;
    public final jx9 b;

    public gx9(jx9 jx9Var, byte b) {
        this.a = b;
        this.b = jx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jx9 jx9Var = this.b;
        switch (b) {
            case 0:
                jx9Var.c();
                return;
            default:
                jx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                jx9Var.c = System.currentTimeMillis();
                jx9Var.invalidate();
                try {
                    jx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(jx9Var.h, 59500L);
                return;
        }
    }
}
