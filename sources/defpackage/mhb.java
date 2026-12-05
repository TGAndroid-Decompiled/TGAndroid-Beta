package defpackage;
public final class mhb implements Runnable {
    public final byte a;
    public final bjb b;
    public final boolean c;

    public mhb(bjb bjbVar, boolean z, byte b) {
        this.a = b;
        this.b = bjbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bjb bjbVar = this.b;
        switch (b) {
            case 0:
                bjbVar.S = null;
                bjbVar.e = false;
                bjbVar.p(z);
                return;
            case 1:
                bjbVar.d(z);
                return;
            default:
                if (!z) {
                    bjbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
