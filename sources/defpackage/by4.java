package defpackage;
public final class by4 implements Runnable {
    public final byte a;
    public final vy4 b;
    public final gfc c;

    public by4(vy4 vy4Var, gfc gfcVar, byte b) {
        this.a = b;
        this.b = vy4Var;
        this.c = gfcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        vy4 vy4Var = this.b;
        switch (b) {
            case 0:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                return;
            case 1:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                return;
            default:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                return;
        }
    }
}
