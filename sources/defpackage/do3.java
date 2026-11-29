package defpackage;
public final class do3 implements Runnable {
    public final byte a;
    public final io3 b;
    public final String c;

    public do3(io3 io3Var, String str, byte b) {
        this.a = b;
        this.b = io3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        io3 io3Var = this.b;
        switch (b) {
            case 0:
                io3Var.D(str);
                return;
            default:
                io3Var.L = str;
                jn3 jn3Var = new jn3(s6c.F0(s6c.K0(str, null, null)), 0L, null, false);
                jn3Var.e = str;
                jn3Var.f = 2131232493;
                io3Var.c(jn3Var);
                return;
        }
    }
}
