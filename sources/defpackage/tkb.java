package defpackage;
public final class tkb implements Runnable {
    public final byte a;
    public final zlb b;

    public tkb(zlb zlbVar, byte b) {
        this.a = b;
        this.b = zlbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zlb zlbVar = this.b;
        switch (b) {
            case 0:
                zlbVar.j0(false);
                zlbVar.f2 = null;
                return;
            default:
                zlbVar.T();
                return;
        }
    }
}
