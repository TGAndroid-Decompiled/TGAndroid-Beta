package defpackage;
public final class js7 implements Runnable {
    public final byte a;
    public final zs7 b;
    public final at7 c;

    public js7(zs7 zs7Var, at7 at7Var, byte b) {
        this.a = b;
        this.b = zs7Var;
        this.c = at7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        at7 at7Var = this.c;
        zs7 zs7Var = this.b;
        switch (b) {
            case 0:
                zs7Var.y0(at7Var.g);
                return;
            case 1:
                zs7Var.y0(at7Var.h);
                return;
            case 2:
                zs7Var.y0(at7Var.d);
                return;
            default:
                zs7Var.getClass();
                if (!at7Var.j) {
                    at7Var.j = true;
                    for (int i = 0; i < 2; i++) {
                        us7 us7Var = zs7Var.b[i].g;
                        if (us7Var != null) {
                            us7Var.h3.O(true);
                        }
                    }
                    return;
                }
                return;
        }
    }
}
