package defpackage;
public final class fr9 implements Runnable {
    public final byte a;
    public final ir9 b;

    public fr9(ir9 ir9Var, byte b) {
        this.a = b;
        this.b = ir9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ir9 ir9Var = this.b;
        switch (b) {
            case 0:
                ir9Var.c();
                return;
            default:
                ir9Var.a.animate().scaleX(1.0f).scaleY(1.0f).setInterpolator(r53.h).setDuration(280L).start();
                ir9Var.c = System.currentTimeMillis();
                ir9Var.invalidate();
                try {
                    ir9Var.performHapticFeedback(3);
                } catch (Exception unused) {
                }
                hm.d3(ir9Var.h, 59500L);
                return;
        }
    }
}
