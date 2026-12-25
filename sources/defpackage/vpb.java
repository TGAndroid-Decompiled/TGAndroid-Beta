package defpackage;
public final class vpb implements Runnable {
    public final byte a;
    public final wpb b;

    public vpb(wpb wpbVar, byte b) {
        this.a = b;
        this.b = wpbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wpb wpbVar = this.b;
        switch (b) {
            case 0:
                xpb xpbVar = wpbVar.v;
                xpbVar.s = 0;
                xpbVar.requestLayout();
                ypb ypbVar = xpbVar.O;
                ypbVar.L(ypbVar.getWidth(), ypbVar.getHeight());
                ypbVar.requestLayout();
                return;
            case 1:
                xpb xpbVar2 = wpbVar.v;
                xpbVar2.s = 0;
                xpbVar2.requestLayout();
                ypb ypbVar2 = xpbVar2.O;
                ypbVar2.L(ypbVar2.getWidth(), ypbVar2.getHeight());
                ypbVar2.requestLayout();
                return;
            case 2:
                wpbVar.v.post(new vpb(wpbVar, (byte) 3));
                return;
            default:
                wpbVar.v.y = true;
                return;
        }
    }
}
