package defpackage;
public final class sp7 implements Runnable {
    public final byte a;
    public final hq7 b;
    public final iq7 c;

    public sp7(hq7 hq7Var, iq7 iq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
        this.c = iq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iq7 iq7Var = this.c;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.n0(iq7Var.g);
                return;
            case 1:
                hq7Var.n0(iq7Var.h);
                return;
            case 2:
                hq7Var.n0(iq7Var.d);
                return;
            default:
                hq7Var.getClass();
                if (!iq7Var.j) {
                    iq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        dq7 dq7Var = hq7Var.b[i].g;
                        if (dq7Var != null) {
                            dq7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
