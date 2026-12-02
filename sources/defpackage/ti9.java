package defpackage;
public final class ti9 implements Runnable {
    public final byte a;
    public final wi9 b;

    public ti9(wi9 wi9Var, byte b) {
        this.a = b;
        this.b = wi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi9 wi9Var = this.b;
        switch (b) {
            case 0:
                pi9 pi9Var = wi9Var.c;
                if (!pi9Var.k.isEmpty()) {
                    pi9Var.k.clear();
                    pi9Var.p();
                    return;
                }
                return;
            case 1:
                pi9 pi9Var2 = wi9Var.c;
                if (!pi9Var2.l.isEmpty()) {
                    pi9Var2.l.clear();
                    pi9Var2.p();
                    return;
                }
                return;
            case 2:
                pi9 pi9Var3 = wi9Var.c;
                if (!pi9Var3.m.isEmpty()) {
                    pi9Var3.m.clear();
                    pi9Var3.p();
                    return;
                }
                return;
            case 3:
                wi9Var.c.t(oi9.a);
                return;
            case 4:
                wi9Var.c.t(oi9.b);
                return;
            default:
                wi9Var.c.t(oi9.c);
                return;
        }
    }
}
