package defpackage;
public final class sw9 implements Runnable {
    public final byte a;
    public final vw9 b;

    public sw9(vw9 vw9Var, byte b) {
        this.a = b;
        this.b = vw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vw9 vw9Var = this.b;
        switch (b) {
            case 0:
                vw9Var.c();
                return;
            default:
                vw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(h63.h).setDuration(280L).start();
                vw9Var.c = System.currentTimeMillis();
                vw9Var.invalidate();
                try {
                    vw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                nm.i3(vw9Var.h, 59500L);
                return;
        }
    }
}
