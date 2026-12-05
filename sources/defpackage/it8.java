package defpackage;
public final class it8 implements Runnable {
    public final byte a;
    public final nt8 b;

    public it8(nt8 nt8Var, byte b) {
        this.a = b;
        this.b = nt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt8 nt8Var = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = nt8Var.h;
                if (tl2Var != null) {
                    tl2Var.close();
                    return;
                }
                return;
            default:
                nt8Var.a();
                return;
        }
    }
}
