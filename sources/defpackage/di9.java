package defpackage;
public final class di9 implements Runnable {
    public final byte a;
    public final ji9 b;

    public di9(ji9 ji9Var, byte b) {
        this.a = b;
        this.b = ji9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ji9 ji9Var = this.b;
        switch (b) {
            case 0:
                ii9 ii9Var = ji9Var.a;
                if (ii9Var != null) {
                    ii9Var.u();
                    return;
                }
                return;
            case 1:
                ji9Var.c.a(ji9Var.r);
                hi9 hi9Var = ji9Var.d;
                hi9Var.getClass();
                hi9Var.postRunnable(new gi9(hi9Var, (byte) 1));
                ji9Var.d = null;
                return;
            default:
                ji9Var.c.q(ji9Var.y);
                return;
        }
    }
}
