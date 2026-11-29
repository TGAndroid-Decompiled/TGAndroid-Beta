package defpackage;
public final class cbb implements Runnable {
    public final byte a;
    public final ibb b;

    public cbb(ibb ibbVar, byte b) {
        this.a = b;
        this.b = ibbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ibb ibbVar = this.b;
        switch (b) {
            case 0:
                ibbVar.b();
                return;
            case 1:
                hm.c3(new cbb(ibbVar, (byte) 0));
                return;
            case 2:
                ibbVar.dismiss();
                return;
            default:
                kk9 kk9Var = ibbVar.I;
                if (kk9Var != null) {
                    kk9Var.a(null);
                    ibbVar.I = null;
                }
                ibbVar.dismiss();
                return;
        }
    }
}
