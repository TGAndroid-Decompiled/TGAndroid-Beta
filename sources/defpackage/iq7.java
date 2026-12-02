package defpackage;
public final class iq7 implements Runnable {
    public final byte a;
    public final xq7 b;
    public final yq7 c;

    public iq7(xq7 xq7Var, yq7 yq7Var, byte b) {
        this.a = b;
        this.b = xq7Var;
        this.c = yq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yq7 yq7Var = this.c;
        xq7 xq7Var = this.b;
        switch (b) {
            case 0:
                xq7Var.o0(yq7Var.g);
                return;
            case 1:
                xq7Var.o0(yq7Var.h);
                return;
            case 2:
                xq7Var.o0(yq7Var.d);
                return;
            default:
                xq7Var.getClass();
                if (!yq7Var.j) {
                    yq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        tq7 tq7Var = xq7Var.b[i].g;
                        if (tq7Var != null) {
                            tq7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
