package defpackage;
public final class fcb implements Runnable {
    public final byte a;
    public final gcb b;

    public fcb(gcb gcbVar, byte b) {
        this.a = b;
        this.b = gcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gcb gcbVar = this.b;
        switch (b) {
            case 0:
                hcb hcbVar = gcbVar.v;
                hcbVar.s = 0;
                hcbVar.requestLayout();
                icb icbVar = hcbVar.L;
                icbVar.L(icbVar.getWidth(), icbVar.getHeight());
                icbVar.requestLayout();
                return;
            case 1:
                hcb hcbVar2 = gcbVar.v;
                hcbVar2.s = 0;
                hcbVar2.requestLayout();
                icb icbVar2 = hcbVar2.L;
                icbVar2.L(icbVar2.getWidth(), icbVar2.getHeight());
                icbVar2.requestLayout();
                return;
            case 2:
                gcbVar.v.post(new fcb(gcbVar, (byte) 3));
                return;
            default:
                gcbVar.v.y = true;
                return;
        }
    }
}
