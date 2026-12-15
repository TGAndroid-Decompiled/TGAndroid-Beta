package defpackage;
public final class jx9 implements Runnable {
    public final byte a;
    public final mx9 b;

    public jx9(mx9 mx9Var, byte b) {
        this.a = b;
        this.b = mx9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mx9 mx9Var = this.b;
        switch (b) {
            case 0:
                mx9Var.c();
                return;
            default:
                mx9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(f73.h).setDuration(280L).start();
                mx9Var.c = System.currentTimeMillis();
                mx9Var.invalidate();
                try {
                    mx9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(mx9Var.h, 59500L);
                return;
        }
    }
}
