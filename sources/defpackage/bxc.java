package defpackage;
public final class bxc implements Runnable {
    public final byte a;
    public final gxc b;
    public final int c;

    public bxc(gxc gxcVar, int i, byte b) {
        this.a = b;
        this.b = gxcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gxc gxcVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new bxc(gxcVar, i, (byte) 2));
                return;
            case 1:
                bm.f3(new bxc(gxcVar, i, (byte) 3));
                return;
            case 2:
                gxcVar.c(i);
                return;
            default:
                gxcVar.a(i);
                return;
        }
    }
}
