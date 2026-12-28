package defpackage;
public final class hl9 implements Runnable {
    public final byte a;
    public final ml9 b;

    public hl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                dl9 dl9Var = ml9Var.d;
                if (!dl9Var.l.isEmpty()) {
                    dl9Var.l.clear();
                    dl9Var.r();
                    return;
                }
                return;
            case 1:
                dl9 dl9Var2 = ml9Var.d;
                if (!dl9Var2.m.isEmpty()) {
                    dl9Var2.m.clear();
                    dl9Var2.r();
                    return;
                }
                return;
            case 2:
                dl9 dl9Var3 = ml9Var.d;
                if (!dl9Var3.n.isEmpty()) {
                    dl9Var3.n.clear();
                    dl9Var3.r();
                    return;
                }
                return;
            case 3:
                ml9Var.d.w(cl9.b);
                return;
            case 4:
                ml9Var.d.w(cl9.d);
                return;
            case 5:
                ml9Var.d.w(cl9.e);
                return;
            default:
                ja5 ja5Var = ml9Var.e;
                if (ja5Var != null && !ja5Var.g && !ja5Var.i) {
                    ja5Var.f();
                }
                il9 il9Var = ml9Var.h;
                if (il9Var != null) {
                    il9Var.run();
                    return;
                }
                return;
        }
    }
}
