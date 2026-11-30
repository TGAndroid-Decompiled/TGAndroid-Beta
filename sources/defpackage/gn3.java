package defpackage;
public final class gn3 implements Runnable {
    public final byte a;
    public final ln3 b;
    public final String c;

    public gn3(ln3 ln3Var, String str, byte b) {
        this.a = b;
        this.b = ln3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ln3 ln3Var = this.b;
        switch (b) {
            case 0:
                ln3Var.D(str);
                return;
            default:
                ln3Var.L = str;
                mm3 mm3Var = new mm3(i6c.F0(i6c.K0(str, null, null)), 0L, null, false);
                mm3Var.e = str;
                mm3Var.f = 2131232495;
                ln3Var.c(mm3Var);
                return;
        }
    }
}
