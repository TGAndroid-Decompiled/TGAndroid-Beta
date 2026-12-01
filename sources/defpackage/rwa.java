package defpackage;
public final class rwa implements Runnable {
    public final byte a;
    public final tza b;
    public final vy4 c;

    public rwa(tza tzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = tzaVar;
        this.c = vy4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vy4 vy4Var = this.c;
        tza tzaVar = this.b;
        switch (b) {
            case 0:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    tzaVar.M0 = true;
                }
                tzaVar.dismiss();
                return;
            default:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    tzaVar.M0 = true;
                }
                tzaVar.dismiss();
                return;
        }
    }
}
