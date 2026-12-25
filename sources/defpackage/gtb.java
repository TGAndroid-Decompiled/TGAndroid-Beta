package defpackage;
public final class gtb implements Runnable {
    public final byte a;
    public final uub b;
    public final boolean c;

    public gtb(uub uubVar, boolean z, byte b) {
        this.a = b;
        this.b = uubVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        uub uubVar = this.b;
        switch (b) {
            case 0:
                uubVar.V = null;
                uubVar.e = false;
                uubVar.p(z);
                return;
            case 1:
                uubVar.d(z);
                return;
            default:
                if (!z) {
                    uubVar.N0.b(false, false);
                    return;
                }
                return;
        }
    }
}
