package defpackage;
public final class oja implements Runnable {
    public final byte a;
    public final zja b;

    public oja(zja zjaVar, byte b) {
        this.a = b;
        this.b = zjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zja zjaVar = this.b;
        switch (b) {
            case 0:
                zjaVar.k0();
                return;
            case 1:
                e21.u(zjaVar.getParentActivity(), ki6.M0(2131752077, null));
                return;
            default:
                zjaVar.c.j3.O(true);
                return;
        }
    }
}
