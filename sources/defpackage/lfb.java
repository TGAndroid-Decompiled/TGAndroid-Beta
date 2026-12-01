package defpackage;
public final class lfb implements Runnable {
    public final byte a;
    public final rgb b;

    public lfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rgb rgbVar = this.b;
        switch (b) {
            case 0:
                rgbVar.j0(false);
                rgbVar.f2 = null;
                return;
            case 1:
                rgbVar.j0(false);
                rgbVar.f2 = null;
                return;
            default:
                rgbVar.T();
                return;
        }
    }
}
