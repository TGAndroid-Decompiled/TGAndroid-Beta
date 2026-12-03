package defpackage;
public final class si9 implements Runnable {
    public final byte a;
    public final vi9 b;

    public si9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = vi9Var.c;
                if (!oi9Var.k.isEmpty()) {
                    oi9Var.k.clear();
                    oi9Var.p();
                    return;
                }
                return;
            case 1:
                oi9 oi9Var2 = vi9Var.c;
                if (!oi9Var2.l.isEmpty()) {
                    oi9Var2.l.clear();
                    oi9Var2.p();
                    return;
                }
                return;
            case 2:
                oi9 oi9Var3 = vi9Var.c;
                if (!oi9Var3.m.isEmpty()) {
                    oi9Var3.m.clear();
                    oi9Var3.p();
                    return;
                }
                return;
            case 3:
                vi9Var.c.t(ni9.a);
                return;
            case 4:
                vi9Var.c.t(ni9.b);
                return;
            default:
                vi9Var.c.t(ni9.c);
                return;
        }
    }
}
