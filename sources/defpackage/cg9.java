package defpackage;
public final class cg9 implements Runnable {
    public final byte a;
    public final fg9 b;

    public cg9(fg9 fg9Var, byte b) {
        this.a = b;
        this.b = fg9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fg9 fg9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = fg9Var.c;
                if (!yf9Var.k.isEmpty()) {
                    yf9Var.k.clear();
                    yf9Var.p();
                    return;
                }
                return;
            case 1:
                yf9 yf9Var2 = fg9Var.c;
                if (!yf9Var2.l.isEmpty()) {
                    yf9Var2.l.clear();
                    yf9Var2.p();
                    return;
                }
                return;
            case 2:
                yf9 yf9Var3 = fg9Var.c;
                if (!yf9Var3.m.isEmpty()) {
                    yf9Var3.m.clear();
                    yf9Var3.p();
                    return;
                }
                return;
            case 3:
                fg9Var.c.t(xf9.a);
                return;
            case 4:
                fg9Var.c.t(xf9.b);
                return;
            default:
                fg9Var.c.t(xf9.c);
                return;
        }
    }
}
