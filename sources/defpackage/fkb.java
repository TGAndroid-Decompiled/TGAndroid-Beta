package defpackage;
public final class fkb implements Runnable {
    public final byte a;
    public final ulb b;
    public final boolean c;

    public fkb(ulb ulbVar, boolean z, byte b) {
        this.a = b;
        this.b = ulbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ulb ulbVar = this.b;
        switch (b) {
            case 0:
                ulbVar.S = null;
                ulbVar.e = false;
                ulbVar.p(z);
                return;
            case 1:
                ulbVar.d(z);
                return;
            default:
                if (!z) {
                    ulbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
