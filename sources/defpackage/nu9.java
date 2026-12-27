package defpackage;
public final class nu9 implements Runnable {
    public final byte a;
    public final su9 b;

    public nu9(su9 su9Var, byte b) {
        this.a = b;
        this.b = su9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        su9 su9Var = this.b;
        switch (b) {
            case 0:
                ju9 ju9Var = su9Var.d;
                if (!ju9Var.l.isEmpty()) {
                    ju9Var.l.clear();
                    ju9Var.r();
                    return;
                }
                return;
            case 1:
                ju9 ju9Var2 = su9Var.d;
                if (!ju9Var2.m.isEmpty()) {
                    ju9Var2.m.clear();
                    ju9Var2.r();
                    return;
                }
                return;
            case 2:
                ju9 ju9Var3 = su9Var.d;
                if (!ju9Var3.n.isEmpty()) {
                    ju9Var3.n.clear();
                    ju9Var3.r();
                    return;
                }
                return;
            case 3:
                su9Var.d.w(iu9.b);
                return;
            case 4:
                su9Var.d.w(iu9.d);
                return;
            case 5:
                su9Var.d.w(iu9.e);
                return;
            default:
                me5 me5Var = su9Var.e;
                if (me5Var != null && !me5Var.g && !me5Var.i) {
                    me5Var.f();
                }
                ou9 ou9Var = su9Var.h;
                if (ou9Var != null) {
                    ou9Var.run();
                    return;
                }
                return;
        }
    }
}
