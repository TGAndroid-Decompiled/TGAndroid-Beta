package defpackage;
public final class edb implements Runnable {
    public final byte a;
    public final seb b;
    public final boolean c;

    public edb(seb sebVar, boolean z, byte b) {
        this.a = b;
        this.b = sebVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        seb sebVar = this.b;
        switch (b) {
            case 0:
                sebVar.S = null;
                sebVar.e = false;
                sebVar.p(z);
                return;
            case 1:
                sebVar.d(z);
                return;
            default:
                if (!z) {
                    sebVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
