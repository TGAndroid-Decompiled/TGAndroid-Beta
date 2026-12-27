package defpackage;
public final class sxe implements Runnable {
    public final byte a;
    public final vxe b;

    public sxe(vxe vxeVar, byte b) {
        this.a = b;
        this.b = vxeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vxe vxeVar = this.b;
        switch (b) {
            case 0:
                vxeVar.performClick();
                return;
            default:
                vxeVar.h.invalidate();
                vxeVar.n.invalidate();
                vxeVar.e.invalidate();
                return;
        }
    }
}
