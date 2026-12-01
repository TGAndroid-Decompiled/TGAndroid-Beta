package defpackage;
public final class hp7 implements Runnable {
    public final byte a;
    public final dq7 b;
    public final int c;

    public hp7(dq7 dq7Var, int i, byte b) {
        this.a = b;
        this.b = dq7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        zp7 zp7Var;
        byte b = this.a;
        int i = this.c;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                if (!dq7Var.h && (zp7Var = dq7Var.b[i].f) != null) {
                    zp7Var.post(new hp7(dq7Var, i, (byte) 2));
                    return;
                }
                return;
            case 1:
                dq7Var.O0(i);
                dq7Var.M0(i);
                return;
            default:
                dq7Var.M0(i);
                return;
        }
    }
}
