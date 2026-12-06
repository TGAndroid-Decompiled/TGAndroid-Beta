package defpackage;
public final class ot8 implements Runnable {
    public final byte a;
    public final tt8 b;

    public ot8(tt8 tt8Var, byte b) {
        this.a = b;
        this.b = tt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tt8 tt8Var = this.b;
        switch (b) {
            case 0:
                yl2 yl2Var = tt8Var.h;
                if (yl2Var != null) {
                    yl2Var.close();
                    return;
                }
                return;
            default:
                tt8Var.a();
                return;
        }
    }
}
