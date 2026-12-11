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
                am.f3(new ngb(tgbVar, (byte) 0));
                return;
            case 2:
                tgbVar.dismiss();
                return;
            default:
                ox9 ox9Var = tgbVar.I;
                if (ox9Var != null) {
                    ox9Var.a(null);
                    tgbVar.I = null;
                }
                tgbVar.dismiss();
                return;
        }
    }
}
