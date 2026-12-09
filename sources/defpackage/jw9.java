package defpackage;
public final class jw9 implements Runnable {
    public final byte a;
    public final mw9 b;

    public jw9(mw9 mw9Var, byte b) {
        this.a = b;
        this.b = mw9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mw9 mw9Var = this.b;
        switch (b) {
            case 0:
                mw9Var.c();
                return;
            default:
                mw9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(t63.h).setDuration(280L).start();
                mw9Var.c = System.currentTimeMillis();
                mw9Var.invalidate();
                try {
                    mw9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                bm.g3(mw9Var.h, 59500L);
                return;
        }
    }
}
