package defpackage;
public final class p28 implements Runnable {
    public final byte a;
    public final oib b;

    public p28(oib oibVar, byte b) {
        this.a = b;
        this.b = oibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oib oibVar = this.b;
        switch (b) {
            case 0:
                f38 f38Var = oibVar.O1;
                if (f38Var != null) {
                    f38Var.D0();
                    return;
                }
                return;
            default:
                oibVar.e2.q1.setVisibility(8);
                return;
        }
    }
}
