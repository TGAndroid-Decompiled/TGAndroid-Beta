package defpackage;
public final class hfb implements Runnable {
    public final byte a;
    public final vgb b;
    public final boolean c;

    public hfb(vgb vgbVar, boolean z, byte b) {
        this.a = b;
        this.b = vgbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.S = null;
                vgbVar.e = false;
                vgbVar.p(z);
                return;
            case 1:
                vgbVar.d(z);
                return;
            default:
                if (!z) {
                    vgbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
