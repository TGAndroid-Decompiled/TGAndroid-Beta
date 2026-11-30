package defpackage;
public final class eq9 implements Runnable {
    public final byte a;
    public final hq9 b;

    public eq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                if (hq9Var.W != 0) {
                    hq9Var.V = true;
                    return;
                }
                return;
            default:
                hq9Var.c();
                return;
        }
    }
}
