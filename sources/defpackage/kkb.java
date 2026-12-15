package defpackage;
public final class kkb implements Runnable {
    public final byte a;
    public final zlb b;
    public final boolean c;

    public kkb(zlb zlbVar, boolean z, byte b) {
        this.a = b;
        this.b = zlbVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.S = null;
                zlbVar.e = false;
                zlbVar.p(z);
                return;
            case 1:
                zlbVar.d(z);
                return;
            default:
                if (!z) {
                    zlbVar.K0.b(false, false);
                    return;
                }
                return;
        }
    }
}
