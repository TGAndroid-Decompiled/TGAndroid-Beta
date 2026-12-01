package defpackage;
public final class gt9 implements Runnable {
    public final byte a;
    public final jt9 b;

    public gt9(jt9 jt9Var, byte b) {
        this.a = b;
        this.b = jt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jt9 jt9Var = this.b;
        switch (b) {
            case 0:
                jt9Var.c();
                return;
            default:
                jt9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(q53.h).setDuration(280L).start();
                jt9Var.c = System.currentTimeMillis();
                jt9Var.invalidate();
                try {
                    jt9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                gl.e3(jt9Var.h, 59500L);
                return;
        }
    }
}
