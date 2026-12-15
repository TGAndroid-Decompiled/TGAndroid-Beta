package defpackage;
public final class cm9 implements Runnable {
    public final byte a;
    public final gm9 b;

    public cm9(gm9 gm9Var, byte b) {
        this.a = b;
        this.b = gm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gm9 gm9Var = this.b;
        switch (b) {
            case 0:
                yl9 yl9Var = gm9Var.c;
                if (!yl9Var.k.isEmpty()) {
                    yl9Var.k.clear();
                    yl9Var.r();
                    return;
                }
                return;
            case 1:
                yl9 yl9Var2 = gm9Var.c;
                if (!yl9Var2.l.isEmpty()) {
                    yl9Var2.l.clear();
                    yl9Var2.r();
                    return;
                }
                return;
            case 2:
                yl9 yl9Var3 = gm9Var.c;
                if (!yl9Var3.m.isEmpty()) {
                    yl9Var3.m.clear();
                    yl9Var3.r();
                    return;
                }
                return;
            case 3:
                gm9Var.c.w(xl9.b);
                return;
            case 4:
                gm9Var.c.w(xl9.d);
                return;
            default:
                gm9Var.c.w(xl9.e);
                return;
        }
    }
}
