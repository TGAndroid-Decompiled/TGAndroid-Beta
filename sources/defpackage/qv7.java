package defpackage;
public final class qv7 implements Runnable {
    public final byte a;
    public final wv7 b;

    public qv7(wv7 wv7Var, byte b) {
        this.a = b;
        this.b = wv7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wv7 wv7Var = this.b;
        switch (b) {
            case 0:
                wv7Var.dismiss();
                return;
            case 1:
                wv7Var.X0(true, false);
                return;
            default:
                wv7Var.X0(true, false);
                return;
        }
    }
}
