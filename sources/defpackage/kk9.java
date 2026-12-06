package defpackage;
public final class kk9 implements Runnable {
    public final byte a;
    public final nk9 b;

    public kk9(nk9 nk9Var, byte b) {
        this.a = b;
        this.b = nk9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nk9 nk9Var = this.b;
        switch (b) {
            case 0:
                gk9 gk9Var = nk9Var.c;
                if (!gk9Var.k.isEmpty()) {
                    gk9Var.k.clear();
                    gk9Var.p();
                    return;
                }
                return;
            case 1:
                gk9 gk9Var2 = nk9Var.c;
                if (!gk9Var2.l.isEmpty()) {
                    gk9Var2.l.clear();
                    gk9Var2.p();
                    return;
                }
                return;
            case 2:
                gk9 gk9Var3 = nk9Var.c;
                if (!gk9Var3.m.isEmpty()) {
                    gk9Var3.m.clear();
                    gk9Var3.p();
                    return;
                }
                return;
            case 3:
                nk9Var.c.t(fk9.a);
                return;
            case 4:
                nk9Var.c.t(fk9.b);
                return;
            default:
                nk9Var.c.t(fk9.c);
                return;
        }
    }
}
