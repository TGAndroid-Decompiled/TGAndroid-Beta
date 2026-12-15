package defpackage;
public final class up3 implements Runnable {
    public final byte a;
    public final zp3 b;
    public final String c;

    public up3(zp3 zp3Var, String str, byte b) {
        this.a = b;
        this.b = zp3Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zp3 zp3Var = this.b;
        switch (b) {
            case 0:
                zp3Var.D(str);
                return;
            default:
                zp3Var.L = str;
                uo3 uo3Var = new uo3(zdc.A0(zdc.F0(str, null, null, false)), 0L, null, false);
                uo3Var.e = str;
                uo3Var.f = 2131232502;
                zp3Var.c(uo3Var);
                return;
        }
    }
}
