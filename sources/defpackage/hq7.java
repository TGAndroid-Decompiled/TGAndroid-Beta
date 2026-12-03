package defpackage;
public final class hq7 implements Runnable {
    public final byte a;
    public final wq7 b;
    public final xq7 c;

    public hq7(wq7 wq7Var, xq7 xq7Var, byte b) {
        this.a = b;
        this.b = wq7Var;
        this.c = xq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xq7 xq7Var = this.c;
        wq7 wq7Var = this.b;
        switch (b) {
            case 0:
                wq7Var.o0(xq7Var.g);
                return;
            case 1:
                wq7Var.o0(xq7Var.h);
                return;
            case 2:
                wq7Var.o0(xq7Var.d);
                return;
            default:
                wq7Var.getClass();
                if (!xq7Var.j) {
                    xq7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        sq7 sq7Var = wq7Var.b[i].g;
                        if (sq7Var != null) {
                            sq7Var.g3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
