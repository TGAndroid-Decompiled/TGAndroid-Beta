package defpackage;
public final class sp3 implements Runnable {
    public final byte a;
    public final xp3 b;
    public final String c;

    public sp3(xp3 xp3Var, String str, byte b) {
        this.a = b;
        this.b = xp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xp3 xp3Var = this.b;
        switch (b) {
            case 0:
                xp3Var.D(str);
                return;
            default:
                xp3Var.L = str;
                uo3 uo3Var = new uo3(qdc.A0(qdc.F0(str, null, null, false)), 0L, null, false);
                uo3Var.e = str;
                uo3Var.f = 2131232502;
                xp3Var.c(uo3Var);
                return;
        }
    }
}
