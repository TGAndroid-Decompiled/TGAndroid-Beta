package defpackage;
public final class sib implements Runnable {
    public final byte a;
    public final gkb b;
    public final boolean c;

    public sib(gkb gkbVar, boolean z, byte b) {
        this.a = b;
        this.b = gkbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.S = null;
                gkbVar.e = false;
                gkbVar.p(z);
                return;
            case 1:
                gkbVar.d(z);
                return;
            default:
                if (!z) {
                    gkbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
