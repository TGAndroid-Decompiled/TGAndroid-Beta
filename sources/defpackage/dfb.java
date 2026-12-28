package defpackage;
public final class dfb implements Runnable {
    public final byte a;
    public final efb b;

    public dfb(efb efbVar, byte b) {
        this.a = b;
        this.b = efbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        efb efbVar = this.b;
        switch (b) {
            case 0:
                ffb ffbVar = efbVar.v;
                ffbVar.s = 0;
                ffbVar.requestLayout();
                gfb gfbVar = ffbVar.O;
                gfbVar.L(gfbVar.getWidth(), gfbVar.getHeight());
                gfbVar.requestLayout();
                return;
            case 1:
                ffb ffbVar2 = efbVar.v;
                ffbVar2.s = 0;
                ffbVar2.requestLayout();
                gfb gfbVar2 = ffbVar2.O;
                gfbVar2.L(gfbVar2.getWidth(), gfbVar2.getHeight());
                gfbVar2.requestLayout();
                return;
            case 2:
                efbVar.v.post(new dfb(efbVar, (byte) 3));
                return;
            default:
                efbVar.v.y = true;
                return;
        }
    }
}
