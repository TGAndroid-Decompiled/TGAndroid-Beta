package defpackage;
public final class o09 implements Runnable {
    public final byte a;
    public final r09 b;

    public o09(r09 r09Var, byte b) {
        this.a = b;
        this.b = r09Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r09 r09Var = this.b;
        switch (b) {
            case 0:
                r09Var.invalidate();
                return;
            default:
                yi9 yi9Var = r09Var.L;
                yi9Var.getAnimatedDrawable().J(0, true, false);
                yi9Var.d();
                return;
        }
    }
}
