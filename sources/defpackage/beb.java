package defpackage;
public final class beb implements Runnable {
    public final byte a;
    public final qfb b;
    public final boolean c;

    public beb(qfb qfbVar, boolean z, byte b) {
        this.a = b;
        this.b = qfbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        qfb qfbVar = this.b;
        switch (b) {
            case 0:
                qfbVar.S = null;
                qfbVar.e = false;
                qfbVar.p(z);
                return;
            case 1:
                qfbVar.d(z);
                return;
            default:
                if (!z) {
                    qfbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
