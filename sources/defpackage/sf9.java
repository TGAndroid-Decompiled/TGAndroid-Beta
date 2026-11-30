package defpackage;
public final class sf9 implements Runnable {
    public final byte a;
    public final vf9 b;

    public sf9(vf9 vf9Var, byte b) {
        this.a = b;
        this.b = vf9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vf9 vf9Var = this.b;
        switch (b) {
            case 0:
                of9 of9Var = vf9Var.c;
                if (!of9Var.k.isEmpty()) {
                    of9Var.k.clear();
                    of9Var.p();
                    return;
                }
                return;
            case 1:
                of9 of9Var2 = vf9Var.c;
                if (!of9Var2.l.isEmpty()) {
                    of9Var2.l.clear();
                    of9Var2.p();
                    return;
                }
                return;
            case 2:
                of9 of9Var3 = vf9Var.c;
                if (!of9Var3.m.isEmpty()) {
                    of9Var3.m.clear();
                    of9Var3.p();
                    return;
                }
                return;
            case 3:
                vf9Var.c.t(nf9.a);
                return;
            case 4:
                vf9Var.c.t(nf9.b);
                return;
            default:
                vf9Var.c.t(nf9.c);
                return;
        }
    }
}
