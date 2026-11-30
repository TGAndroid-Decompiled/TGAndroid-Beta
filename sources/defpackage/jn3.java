package defpackage;
public final class jn3 implements Runnable {
    public final byte a;
    public final on3 b;
    public final String c;

    public jn3(on3 on3Var, String str, byte b) {
        this.a = b;
        this.b = on3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        on3 on3Var = this.b;
        switch (b) {
            case 0:
                on3Var.D(str);
                return;
            default:
                on3Var.L = str;
                om3 om3Var = new om3(p7c.F0(p7c.K0(str, null, null)), 0L, null, false);
                om3Var.e = str;
                om3Var.f = 2131232495;
                on3Var.c(om3Var);
                return;
        }
    }
}
