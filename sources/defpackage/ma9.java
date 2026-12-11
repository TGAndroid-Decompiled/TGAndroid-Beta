package defpackage;
public final class ma9 implements Runnable {
    public final byte a;
    public final sp0 b;
    public final ca9 c;

    public ma9(sp0 sp0Var, ca9 ca9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = ca9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca9 ca9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                am.f3(new ma9(sp0Var, ca9Var, (byte) 1));
                return;
            default:
                sp0Var.removeView(ca9Var);
                return;
        }
    }
}
