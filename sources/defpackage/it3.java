package defpackage;
public final class it3 implements Runnable {
    public final byte a;
    public final nt3 b;
    public final String c;

    public it3(nt3 nt3Var, String str, byte b) {
        this.a = b;
        this.b = nt3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        nt3 nt3Var = this.b;
        switch (b) {
            case 0:
                nt3Var.D(str);
                return;
            default:
                nt3Var.O = str;
                hs3 hs3Var = new hs3(a8e.B0(a8e.G0(str, null, null)), 0L, null, false);
                hs3Var.e = str;
                hs3Var.f = 2131232507;
                nt3Var.b(hs3Var);
                return;
        }
    }
}
