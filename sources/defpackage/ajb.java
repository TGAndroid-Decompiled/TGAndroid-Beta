package defpackage;
public final class ajb implements Runnable {
    public final byte a;
    public final gkb b;

    public ajb(gkb gkbVar, byte b) {
        this.a = b;
        this.b = gkbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gkb gkbVar = this.b;
        switch (b) {
            case 0:
                gkbVar.j0(false);
                gkbVar.f2 = null;
                return;
            case 1:
                gkbVar.j0(false);
                gkbVar.f2 = null;
                return;
            default:
                gkbVar.T();
                return;
        }
    }
}
