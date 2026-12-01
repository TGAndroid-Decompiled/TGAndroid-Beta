package defpackage;
public final class co3 implements Runnable {
    public final byte a;
    public final io3 b;
    public final String c;

    public co3(io3 io3Var, String str, byte b) {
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
                hn3 hn3Var = new hn3(u8c.z0(u8c.E0(str, null, null)), 0L, null, false);
                hn3Var.e = str;
                hn3Var.f = 2131232495;
                io3Var.c(hn3Var);
                return;
        }
    }
}
