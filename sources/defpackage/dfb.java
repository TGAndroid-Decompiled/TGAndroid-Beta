package defpackage;
public final class dfb implements Runnable {
    public final byte a;
    public final rgb b;
    public final boolean c;

    public dfb(rgb rgbVar, boolean z, byte b) {
        this.a = b;
        this.b = rgbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.S = null;
                rgbVar.e = false;
                rgbVar.p(z);
                return;
            case 1:
                rgbVar.d(z);
                return;
            default:
                if (!z) {
                    rgbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
