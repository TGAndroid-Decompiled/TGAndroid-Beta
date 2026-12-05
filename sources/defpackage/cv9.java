package defpackage;
public final class cv9 implements Runnable {
    public final byte a;
    public final fv9 b;

    public cv9(fv9 fv9Var, byte b) {
        this.a = b;
        this.b = fv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fv9 fv9Var = this.b;
        switch (b) {
            case 0:
                fv9Var.c();
                return;
            default:
                fv9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(j63.h).setDuration(280L).start();
                fv9Var.c = System.currentTimeMillis();
                fv9Var.invalidate();
                try {
                    fv9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                pl.f3(fv9Var.h, 59500L);
                return;
        }
    }
}
