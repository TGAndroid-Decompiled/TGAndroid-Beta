package defpackage;
public final class bo3 implements Runnable {
    public final byte a;
    public final ho3 b;
    public final String c;

    public bo3(ho3 ho3Var, String str, byte b) {
        this.a = b;
        this.b = ho3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ho3 ho3Var = this.b;
        switch (b) {
            case 0:
                ho3Var.D(str);
                return;
            default:
                ho3Var.L = str;
                gn3 gn3Var = new gn3(r8c.z0(r8c.E0(str, null, null)), 0L, null, false);
                gn3Var.e = str;
                gn3Var.f = 2131232495;
                ho3Var.c(gn3Var);
                return;
        }
    }
}
