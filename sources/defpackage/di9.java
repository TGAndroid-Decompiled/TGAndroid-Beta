package defpackage;
public final class di9 implements Runnable {
    public final byte a;
    public final gi9 b;

    public di9(gi9 gi9Var, byte b) {
        this.a = b;
        this.b = gi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gi9 gi9Var = this.b;
        switch (b) {
            case 0:
                zh9 zh9Var = gi9Var.c;
                if (!zh9Var.k.isEmpty()) {
                    zh9Var.k.clear();
                    zh9Var.p();
                    return;
                }
                return;
            case 1:
                zh9 zh9Var2 = gi9Var.c;
                if (!zh9Var2.l.isEmpty()) {
                    zh9Var2.l.clear();
                    zh9Var2.p();
                    return;
                }
                return;
            case 2:
                zh9 zh9Var3 = gi9Var.c;
                if (!zh9Var3.m.isEmpty()) {
                    zh9Var3.m.clear();
                    zh9Var3.p();
                    return;
                }
                return;
            case 3:
                gi9Var.c.t(yh9.a);
                return;
            case 4:
                gi9Var.c.t(yh9.b);
                return;
            default:
                gi9Var.c.t(yh9.c);
                return;
        }
    }
}
