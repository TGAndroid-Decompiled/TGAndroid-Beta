package defpackage;
public final class ecb implements Runnable {
    public final byte a;
    public final fcb b;

    public ecb(fcb fcbVar, byte b) {
        this.a = b;
        this.b = fcbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fcb fcbVar = this.b;
        switch (b) {
            case 0:
                gcb gcbVar = fcbVar.v;
                gcbVar.s = 0;
                gcbVar.requestLayout();
                hcb hcbVar = gcbVar.L;
                hcbVar.L(hcbVar.getWidth(), hcbVar.getHeight());
                hcbVar.requestLayout();
                return;
            case 1:
                gcb gcbVar2 = fcbVar.v;
                gcbVar2.s = 0;
                gcbVar2.requestLayout();
                hcb hcbVar2 = gcbVar2.L;
                hcbVar2.L(hcbVar2.getWidth(), hcbVar2.getHeight());
                hcbVar2.requestLayout();
                return;
            case 2:
                fcbVar.v.post(new ecb(fcbVar, (byte) 3));
                return;
            default:
                fcbVar.v.y = true;
                return;
        }
    }
}
