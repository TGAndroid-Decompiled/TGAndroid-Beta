package defpackage;
public final class ab8 implements Runnable {
    public final byte a;
    public final lb8 b;

    public ab8(lb8 lb8Var, byte b) {
        this.a = b;
        this.b = lb8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lb8 lb8Var = this.b;
        switch (b) {
            case 0:
                if (lb8Var.H) {
                    lb8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                lb8Var.h();
                return;
            default:
                int i = lb8.r0;
                lb8Var.h();
                return;
        }
    }
}
