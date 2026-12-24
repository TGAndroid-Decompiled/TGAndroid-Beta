package defpackage;
public final class f65 implements Runnable {
    public final byte a;
    public final o14 b;
    public final int c;

    public f65(o14 o14Var, int i, byte b) {
        this.a = b;
        this.b = o14Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o14 o14Var = this.b;
        switch (b) {
            case 0:
                s37 s37Var = ((h65) ((ue3) o14Var.f).d).d;
                if (s37Var != null) {
                    s37Var.j(i);
                    return;
                }
                return;
            default:
                s37 s37Var2 = ((h65) ((ue3) o14Var.f).d).d;
                if (s37Var2 != null) {
                    s37Var2.k(i);
                    return;
                }
                return;
        }
    }
}
