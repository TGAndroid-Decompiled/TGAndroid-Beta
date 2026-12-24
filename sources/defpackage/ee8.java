package defpackage;
public final class ee8 implements Runnable {
    public final byte a;
    public final he8 b;

    public ee8(he8 he8Var, byte b) {
        this.a = b;
        this.b = he8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.c = null;
                dw8 dw8Var = he8Var.a;
                if (dw8Var != null) {
                    dw8Var.k2();
                    return;
                }
                return;
            default:
                he8Var.b();
                return;
        }
    }
}
