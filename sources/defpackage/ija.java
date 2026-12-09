package defpackage;
public final class ija implements Runnable {
    public final byte a;
    public final tja b;

    public ija(tja tjaVar, byte b) {
        this.a = b;
        this.b = tjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tja tjaVar = this.b;
        switch (b) {
            case 0:
                tjaVar.c0();
                return;
            case 1:
                v11.u(tjaVar.getParentActivity(), kh6.M0(2131752112, null));
                return;
            default:
                tjaVar.c.h3.O(true);
                return;
        }
    }
}
