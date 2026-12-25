package defpackage;
public final class ed8 implements Runnable {
    public final byte a;
    public final hd8 b;

    public ed8(hd8 hd8Var, byte b) {
        this.a = b;
        this.b = hd8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.c = null;
                dv8 dv8Var = hd8Var.a;
                if (dv8Var != null) {
                    dv8Var.k2();
                    return;
                }
                return;
            default:
                hd8Var.b();
                return;
        }
    }
}
