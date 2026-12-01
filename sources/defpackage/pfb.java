package defpackage;
public final class pfb implements Runnable {
    public final byte a;
    public final vgb b;

    public pfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vgb vgbVar = this.b;
        switch (b) {
            case 0:
                vgbVar.j0(false);
                vgbVar.f2 = null;
                return;
            case 1:
                vgbVar.j0(false);
                vgbVar.f2 = null;
                return;
            default:
                vgbVar.T();
                return;
        }
    }
}
