package defpackage;
public final class up8 implements Runnable {
    public final byte a;
    public final xp8 b;

    public up8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.invalidate();
                return;
            default:
                d79 d79Var = xp8Var.L;
                d79Var.getAnimatedDrawable().J(0, true, false);
                d79Var.d();
                return;
        }
    }
}
