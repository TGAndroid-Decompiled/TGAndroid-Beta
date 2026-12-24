package defpackage;
public final class ao9 implements Runnable {
    public final byte a;
    public final fo9 b;

    public ao9(fo9 fo9Var, byte b) {
        this.a = b;
        this.b = fo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fo9 fo9Var = this.b;
        switch (b) {
            case 0:
                wn9 wn9Var = fo9Var.d;
                if (!wn9Var.l.isEmpty()) {
                    wn9Var.l.clear();
                    wn9Var.r();
                    return;
                }
                return;
            case 1:
                wn9 wn9Var2 = fo9Var.d;
                if (!wn9Var2.m.isEmpty()) {
                    wn9Var2.m.clear();
                    wn9Var2.r();
                    return;
                }
                return;
            case 2:
                wn9 wn9Var3 = fo9Var.d;
                if (!wn9Var3.n.isEmpty()) {
                    wn9Var3.n.clear();
                    wn9Var3.r();
                    return;
                }
                return;
            case 3:
                fo9Var.d.w(vn9.b);
                return;
            case 4:
                fo9Var.d.w(vn9.d);
                return;
            case 5:
                fo9Var.d.w(vn9.e);
                return;
            default:
                e95 e95Var = fo9Var.e;
                if (e95Var != null && !e95Var.g && !e95Var.i) {
                    e95Var.f();
                }
                bo9 bo9Var = fo9Var.h;
                if (bo9Var != null) {
                    bo9Var.run();
                    return;
                }
                return;
        }
    }
}
