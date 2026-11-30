package defpackage;
public final class ds9 implements Runnable {
    public final byte a;
    public final hs9 b;

    public ds9(hs9 hs9Var, byte b) {
        this.a = b;
        this.b = hs9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hs9 hs9Var = this.b;
        switch (b) {
            case 0:
                hs9Var.c();
                return;
            default:
                hs9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(v43.h).setDuration(280L).start();
                hs9Var.c = System.currentTimeMillis();
                hs9Var.invalidate();
                try {
                    hs9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                hl.e3(hs9Var.h, 59500L);
                return;
        }
    }
}
