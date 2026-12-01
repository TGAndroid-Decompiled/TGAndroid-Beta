package defpackage;
public final class up5 implements Runnable {
    public final byte a;
    public final vp5 b;

    public up5(vp5 vp5Var, byte b) {
        this.a = b;
        this.b = vp5Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vp5 vp5Var = this.b;
        switch (b) {
            case 0:
                vp5Var.e.P(true);
                return;
            default:
                vp5Var.e.P(true);
                return;
        }
    }
}
