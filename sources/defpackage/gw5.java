package defpackage;
public final class gw5 implements Runnable {
    public final byte a;
    public final iw5 b;
    public final w98 c;

    public gw5(iw5 iw5Var, w98 w98Var, byte b) {
        this.a = b;
        this.b = iw5Var;
        this.c = w98Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w98 w98Var = this.c;
        iw5 iw5Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new gw5(iw5Var, w98Var, (byte) 1));
                return;
            default:
                iw5Var.i = w98Var.a;
                return;
        }
    }
}
