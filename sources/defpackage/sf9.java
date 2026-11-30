package defpackage;
public final class sf9 implements Runnable {
    public final byte a;
    public final eh9 b;

    public sf9(eh9 eh9Var, byte b) {
        this.a = b;
        this.b = eh9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh9 eh9Var = this.b;
        switch (b) {
            case 0:
                vg9 vg9Var = eh9Var.e;
                if (vg9Var != null) {
                    vg9Var.s(eh9Var.K);
                    return;
                }
                return;
            case 1:
                eh9Var.e.t(ug9.a);
                return;
            case 2:
                eh9Var.e.t(ug9.b);
                return;
            default:
                eh9Var.e.t(ug9.c);
                return;
        }
    }
}
