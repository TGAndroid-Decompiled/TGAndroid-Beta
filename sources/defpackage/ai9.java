package defpackage;
public final class ai9 implements Runnable {
    public final byte a;
    public final di9 b;

    public ai9(di9 di9Var, byte b) {
        this.a = b;
        this.b = di9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        di9 di9Var = this.b;
        switch (b) {
            case 0:
                wh9 wh9Var = di9Var.c;
                if (!wh9Var.k.isEmpty()) {
                    wh9Var.k.clear();
                    wh9Var.p();
                    return;
                }
                return;
            case 1:
                wh9 wh9Var2 = di9Var.c;
                if (!wh9Var2.l.isEmpty()) {
                    wh9Var2.l.clear();
                    wh9Var2.p();
                    return;
                }
                return;
            case 2:
                wh9 wh9Var3 = di9Var.c;
                if (!wh9Var3.m.isEmpty()) {
                    wh9Var3.m.clear();
                    wh9Var3.p();
                    return;
                }
                return;
            case 3:
                di9Var.c.t(vh9.a);
                return;
            case 4:
                di9Var.c.t(vh9.b);
                return;
            default:
                di9Var.c.t(vh9.c);
                return;
        }
    }
}
