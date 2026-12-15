package defpackage;
public final class bm9 implements Runnable {
    public final byte a;
    public final fm9 b;

    public bm9(fm9 fm9Var, byte b) {
        this.a = b;
        this.b = fm9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fm9 fm9Var = this.b;
        switch (b) {
            case 0:
                xl9 xl9Var = fm9Var.c;
                if (!xl9Var.k.isEmpty()) {
                    xl9Var.k.clear();
                    xl9Var.r();
                    return;
                }
                return;
            case 1:
                xl9 xl9Var2 = fm9Var.c;
                if (!xl9Var2.l.isEmpty()) {
                    xl9Var2.l.clear();
                    xl9Var2.r();
                    return;
                }
                return;
            case 2:
                xl9 xl9Var3 = fm9Var.c;
                if (!xl9Var3.m.isEmpty()) {
                    xl9Var3.m.clear();
                    xl9Var3.r();
                    return;
                }
                return;
            case 3:
                fm9Var.c.w(wl9.b);
                return;
            case 4:
                fm9Var.c.w(wl9.d);
                return;
            default:
                fm9Var.c.w(wl9.e);
                return;
        }
    }
}
