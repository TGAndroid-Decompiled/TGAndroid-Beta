package defpackage;
public final class sv9 implements Runnable {
    public final byte a;
    public final vv9 b;

    public sv9(vv9 vv9Var, byte b) {
        this.a = b;
        this.b = vv9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vv9 vv9Var = this.b;
        switch (b) {
            case 0:
                if (vv9Var.W != 0) {
                    vv9Var.V = true;
                    return;
                }
                return;
            default:
                vv9Var.c();
                return;
        }
    }
}
