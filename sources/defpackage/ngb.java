package defpackage;
public final class ngb implements Runnable {
    public final byte a;
    public final tgb b;

    public ngb(tgb tgbVar, byte b) {
        this.a = b;
        this.b = tgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tgb tgbVar = this.b;
        switch (b) {
            case 0:
                tgbVar.b();
                return;
            case 1:
                nm.h3(new ngb(tgbVar, (byte) 0));
                return;
            case 2:
                tgbVar.dismiss();
                return;
            default:
                mo9 mo9Var = tgbVar.L;
                if (mo9Var != null) {
                    mo9Var.a(null);
                    tgbVar.L = null;
                }
                tgbVar.dismiss();
                return;
        }
    }
}
