package defpackage;
public final class lib implements Runnable {
    public final byte a;
    public final bkb b;
    public final boolean c;

    public lib(bkb bkbVar, boolean z, byte b) {
        this.a = b;
        this.b = bkbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        bkb bkbVar = this.b;
        switch (b) {
            case 0:
                bkbVar.S = null;
                bkbVar.e = false;
                bkbVar.p(z);
                return;
            case 1:
                bkbVar.d(z);
                return;
            default:
                if (!z) {
                    bkbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
