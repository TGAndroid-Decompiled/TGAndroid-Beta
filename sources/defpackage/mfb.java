package defpackage;
public final class mfb implements Runnable {
    public final byte a;
    public final nfb b;

    public mfb(nfb nfbVar, byte b) {
        this.a = b;
        this.b = nfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nfb nfbVar = this.b;
        switch (b) {
            case 0:
                ofb ofbVar = nfbVar.v;
                ofbVar.s = 0;
                ofbVar.requestLayout();
                pfb pfbVar = ofbVar.L;
                pfbVar.L(pfbVar.getWidth(), pfbVar.getHeight());
                pfbVar.requestLayout();
                return;
            case 1:
                ofb ofbVar2 = nfbVar.v;
                ofbVar2.s = 0;
                ofbVar2.requestLayout();
                pfb pfbVar2 = ofbVar2.L;
                pfbVar2.L(pfbVar2.getWidth(), pfbVar2.getHeight());
                pfbVar2.requestLayout();
                return;
            case 2:
                nfbVar.v.post(new mfb(nfbVar, (byte) 3));
                return;
            default:
                nfbVar.v.y = true;
                return;
        }
    }
}
