package defpackage;
public final class iib implements Runnable {
    public final byte a;
    public final oib b;

    public iib(oib oibVar, byte b) {
        this.a = b;
        this.b = oibVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oib oibVar = this.b;
        switch (b) {
            case 0:
                oibVar.b();
                return;
            case 1:
                nm.h3(new iib(oibVar, (byte) 0));
                return;
            case 2:
                oibVar.dismiss();
                return;
            default:
                fq9 fq9Var = oibVar.L;
                if (fq9Var != null) {
                    fq9Var.a(null);
                    oibVar.L = null;
                }
                oibVar.dismiss();
                return;
        }
    }
}
