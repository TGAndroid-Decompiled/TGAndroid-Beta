package defpackage;
public final class ccb implements Runnable {
    public final byte a;
    public final icb b;

    public ccb(icb icbVar, byte b) {
        this.a = b;
        this.b = icbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                icbVar.b();
                return;
            case 1:
                hl.d3(new ccb(icbVar, (byte) 0));
                return;
            case 2:
                icbVar.dismiss();
                return;
            default:
                hl9 hl9Var = icbVar.I;
                if (hl9Var != null) {
                    hl9Var.a(null);
                    icbVar.I = null;
                }
                icbVar.dismiss();
                return;
        }
    }
}
