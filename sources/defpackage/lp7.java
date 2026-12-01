package defpackage;
public final class lp7 implements Runnable {
    public final byte a;
    public final hq7 b;
    public final int c;

    public lp7(hq7 hq7Var, int i, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        dq7 dq7Var;
        byte b = this.a;
        int i = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                if (!hq7Var.h && (dq7Var = hq7Var.b[i].g) != null) {
                    dq7Var.post(new lp7(hq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                hq7Var.Z0(i);
                hq7Var.X0(i);
                return;
            case 2:
                hq7Var.X0(i);
                return;
            default:
                hq7Var.Z0(i);
                hq7Var.X0(i);
                hq7Var.v1();
                hq7Var.s1(i, false);
                return;
        }
    }
}
