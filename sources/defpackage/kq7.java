package defpackage;
public final class kq7 implements Runnable {
    public final byte a;
    public final lr7 b;
    public final int c;

    public kq7(lr7 lr7Var, int i, byte b) {
        this.a = b;
        this.b = lr7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        gr7 gr7Var;
        byte b = this.a;
        int i = this.c;
        lr7 lr7Var = this.b;
        switch (b) {
            case 0:
                lr7Var.R1(i);
                return;
            case 1:
                if (!lr7Var.h && (gr7Var = lr7Var.b[i].g) != null) {
                    gr7Var.post(new kq7(lr7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                lr7Var.v1(i);
                return;
            case 3:
                lr7Var.x1(i);
                lr7Var.v1(i);
                lr7Var.R1(i);
                return;
            default:
                lr7Var.x1(i);
                lr7Var.v1(i);
                lr7Var.Z1();
                lr7Var.W1(i, false);
                return;
        }
    }
}
