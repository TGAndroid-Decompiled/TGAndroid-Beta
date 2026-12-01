package defpackage;
public final class pp7 implements Runnable {
    public final byte a;
    public final dq7 b;
    public final eq7 c;

    public pp7(dq7 dq7Var, eq7 eq7Var, byte b) {
        this.a = b;
        this.b = dq7Var;
        this.c = eq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eq7 eq7Var = this.c;
        dq7 dq7Var = this.b;
        switch (b) {
            case 0:
                dq7Var.l0(eq7Var.g);
                return;
            case 1:
                dq7Var.l0(eq7Var.h);
                return;
            case 2:
                dq7Var.l0(eq7Var.d);
                return;
            default:
                dq7Var.getClass();
                if (!eq7Var.j) {
                    eq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        zp7 zp7Var = dq7Var.b[i].f;
                        if (zp7Var != null) {
                            zp7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
