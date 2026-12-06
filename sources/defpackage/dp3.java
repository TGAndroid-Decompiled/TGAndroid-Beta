package defpackage;
public final class dp3 implements Runnable {
    public final byte a;
    public final ip3 b;
    public final String c;

    public dp3(ip3 ip3Var, String str, byte b) {
        this.a = b;
        this.b = ip3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                ip3Var.D(str);
                return;
            default:
                ip3Var.L = str;
                fo3 fo3Var = new fo3(jbc.A0(jbc.F0(str, null, null, false)), 0L, null, false);
                fo3Var.e = str;
                fo3Var.f = 2131232500;
                ip3Var.c(fo3Var);
                return;
        }
    }
}
