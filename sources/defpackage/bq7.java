package defpackage;
public final class bq7 implements Runnable {
    public final byte a;
    public final xq7 b;
    public final int c;

    public bq7(xq7 xq7Var, int i, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        tq7 tq7Var;
        byte b = this.a;
        int i = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                if (!xq7Var.h && (tq7Var = xq7Var.b[i].g) != null) {
                    tq7Var.post(new bq7(xq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                xq7Var.b1(i);
                xq7Var.Z0(i);
                return;
            case 2:
                xq7Var.Z0(i);
                return;
            default:
                xq7Var.b1(i);
                xq7Var.Z0(i);
                xq7Var.x1();
                xq7Var.u1(i, false);
                return;
        }
    }
}
