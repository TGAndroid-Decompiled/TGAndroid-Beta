package defpackage;
public final class tw9 implements Runnable {
    public final byte a;
    public final ww9 b;

    public tw9(ww9 ww9Var, byte b) {
        this.a = b;
        this.b = ww9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ww9 ww9Var = this.b;
        switch (b) {
            case 0:
                if (ww9Var.W != 0) {
                    ww9Var.V = true;
                    return;
                }
                return;
            default:
                ww9Var.c();
                return;
        }
    }
}
