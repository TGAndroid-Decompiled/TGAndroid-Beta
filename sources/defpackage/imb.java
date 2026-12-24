package defpackage;
public final class imb implements Runnable {
    public final byte a;
    public final xnb b;
    public final boolean c;

    public imb(xnb xnbVar, boolean z, byte b) {
        this.a = b;
        this.b = xnbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        xnb xnbVar = this.b;
        switch (b) {
            case 0:
                xnbVar.S = null;
                xnbVar.e = false;
                xnbVar.p(z);
                return;
            case 1:
                xnbVar.d(z);
                return;
            default:
                if (!z) {
                    xnbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
