package defpackage;
public final class sl1 implements Runnable {
    public final byte a;
    public final wl1 b;

    public sl1(wl1 wl1Var, byte b) {
        this.a = b;
        this.b = wl1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wl1 wl1Var = this.b;
        switch (b) {
            case 0:
                tl1 tl1Var = wl1Var.o0;
                if (tl1Var != null) {
                    tl1Var.J0(wl1Var);
                    return;
                }
                return;
            default:
                wl1Var.requestLayout();
                return;
        }
    }
}
