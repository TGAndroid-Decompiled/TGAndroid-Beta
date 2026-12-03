package defpackage;
public final class aq7 implements Runnable {
    public final byte a;
    public final wq7 b;
    public final int c;

    public aq7(wq7 wq7Var, int i, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        sq7 sq7Var;
        byte b = this.a;
        int i = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                if (!wq7Var.h && (sq7Var = wq7Var.b[i].g) != null) {
                    sq7Var.post(new aq7(wq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                wq7Var.b1(i);
                wq7Var.Z0(i);
                return;
            case 2:
                wq7Var.Z0(i);
                return;
            default:
                wq7Var.b1(i);
                wq7Var.Z0(i);
                wq7Var.x1();
                wq7Var.u1(i, false);
                return;
        }
    }
}
