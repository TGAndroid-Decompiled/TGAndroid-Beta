package defpackage;
public final class qp7 implements Runnable {
    public final byte a;
    public final gq7 b;
    public final hq7 c;

    public qp7(gq7 gq7Var, hq7 hq7Var, byte b) {
        this.a = b;
        this.b = gq7Var;
        this.c = hq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq7 hq7Var = this.c;
        gq7 gq7Var = this.b;
        switch (b) {
            case 0:
                gq7Var.l0(hq7Var.g);
                return;
            case 1:
                gq7Var.l0(hq7Var.h);
                return;
            case 2:
                gq7Var.l0(hq7Var.d);
                return;
            default:
                gq7Var.getClass();
                if (!hq7Var.j) {
                    hq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        cq7 cq7Var = gq7Var.b[i].f;
                        if (cq7Var != null) {
                            cq7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
