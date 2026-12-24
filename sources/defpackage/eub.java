package defpackage;
public final class eub implements Runnable {
    public final byte a;
    public final svb b;
    public final boolean c;

    public eub(svb svbVar, boolean z, byte b) {
        this.a = b;
        this.b = svbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.V = null;
                svbVar.e = false;
                svbVar.p(z);
                return;
            case 1:
                svbVar.d(z);
                return;
            default:
                if (!z) {
                    svbVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
