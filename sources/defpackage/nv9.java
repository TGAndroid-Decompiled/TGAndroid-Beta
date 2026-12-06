package defpackage;
public final class nv9 implements Runnable {
    public final byte a;
    public final qv9 b;

    public nv9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.c();
                return;
            default:
                qv9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(n63.h).setDuration(280L).start();
                qv9Var.c = System.currentTimeMillis();
                qv9Var.invalidate();
                try {
                    qv9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                ul.f3(qv9Var.h, 59500L);
                return;
        }
    }
}
