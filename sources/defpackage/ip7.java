package defpackage;
public final class ip7 implements Runnable {
    public final byte a;
    public final gq7 b;
    public final int c;

    public ip7(gq7 gq7Var, int i, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        cq7 cq7Var;
        byte b = this.a;
        int i = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                if (!gq7Var.h && (cq7Var = gq7Var.b[i].f) != null) {
                    cq7Var.post(new ip7(gq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                gq7Var.Q0(i);
                gq7Var.O0(i);
                return;
            default:
                gq7Var.O0(i);
                return;
        }
    }
}
