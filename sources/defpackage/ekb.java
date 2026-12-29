package defpackage;
public final class ekb implements Runnable {
    public final byte a;
    public final rlb b;
    public final boolean c;

    public ekb(rlb rlbVar, boolean z, byte b) {
        this.a = b;
        this.b = rlbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rlb rlbVar = this.b;
        switch (b) {
            case 0:
                rlbVar.V = null;
                rlbVar.e = false;
                rlbVar.p(z);
                return;
            case 1:
                rlbVar.d(z);
                return;
            default:
                if (!z) {
                    rlbVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
