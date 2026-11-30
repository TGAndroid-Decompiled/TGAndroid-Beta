package defpackage;
public final class cdb implements Runnable {
    public final byte a;
    public final jeb b;
    public final boolean c;

    public cdb(jeb jebVar, boolean z, byte b) {
        this.a = b;
        this.b = jebVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        jeb jebVar = this.b;
        switch (b) {
            case 0:
                jebVar.d(z);
                return;
            case 1:
                if (!z) {
                    jebVar.K0.b(false, false);
                    return;
                }
                return;
            default:
                jebVar.S = null;
                jebVar.e = false;
                jebVar.p(z);
                return;
        }
    }
}
