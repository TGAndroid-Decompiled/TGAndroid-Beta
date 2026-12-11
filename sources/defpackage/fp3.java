package defpackage;
public final class fp3 implements Runnable {
    public final byte a;
    public final kp3 b;
    public final String c;

    public fp3(kp3 kp3Var, String str, byte b) {
        this.a = b;
        this.b = kp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kp3 kp3Var = this.b;
        switch (b) {
            case 0:
                kp3Var.D(str);
                return;
            default:
                kp3Var.L = str;
                ho3 ho3Var = new ho3(xbc.A0(xbc.F0(str, null, null, false)), 0L, null, false);
                ho3Var.e = str;
                ho3Var.f = 2131232502;
                kp3Var.c(ho3Var);
                return;
        }
    }
}
