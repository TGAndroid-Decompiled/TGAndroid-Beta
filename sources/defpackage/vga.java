package defpackage;
public final class vga implements Runnable {
    public final byte a;
    public final gha b;

    public vga(gha ghaVar, byte b) {
        this.a = b;
        this.b = ghaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gha ghaVar = this.b;
        switch (b) {
            case 0:
                ghaVar.c0();
                return;
            case 1:
                l11.u(ghaVar.getParentActivity(), qf6.M0(2131752111, null));
                return;
            default:
                ghaVar.c.g3.O(true);
                return;
        }
    }
}
