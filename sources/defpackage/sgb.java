package defpackage;
public final class sgb implements Runnable {
    public final byte a;
    public final xgb b;

    public sgb(xgb xgbVar, byte b) {
        this.a = b;
        this.b = xgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xgb xgbVar = this.b;
        switch (b) {
            case 0:
                xgbVar.b();
                return;
            case 1:
                bm.f3(new sgb(xgbVar, (byte) 0));
                return;
            case 2:
                xgbVar.dismiss();
                return;
            default:
                xx9 xx9Var = xgbVar.I;
                if (xx9Var != null) {
                    xx9Var.a(null);
                    xgbVar.I = null;
                }
                xgbVar.dismiss();
                return;
        }
    }
}
