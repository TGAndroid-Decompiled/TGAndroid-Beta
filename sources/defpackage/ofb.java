package defpackage;
public final class ofb implements Runnable {
    public final byte a;
    public final ufb b;

    public ofb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.b();
                return;
            case 1:
                pl.e3(new ofb(ufbVar, (byte) 0));
                return;
            case 2:
                ufbVar.dismiss();
                return;
            default:
                pw9 pw9Var = ufbVar.I;
                if (pw9Var != null) {
                    pw9Var.a(null);
                    ufbVar.I = null;
                }
                ufbVar.dismiss();
                return;
        }
    }
}
