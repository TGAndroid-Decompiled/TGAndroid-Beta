package defpackage;
public final class bhb implements Runnable {
    public final byte a;
    public final chb b;

    public bhb(chb chbVar, byte b) {
        this.a = b;
        this.b = chbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        chb chbVar = this.b;
        switch (b) {
            case 0:
                dhb dhbVar = chbVar.v;
                dhbVar.s = 0;
                dhbVar.requestLayout();
                ehb ehbVar = dhbVar.L;
                ehbVar.L(ehbVar.getWidth(), ehbVar.getHeight());
                ehbVar.requestLayout();
                return;
            case 1:
                dhb dhbVar2 = chbVar.v;
                dhbVar2.s = 0;
                dhbVar2.requestLayout();
                ehb ehbVar2 = dhbVar2.L;
                ehbVar2.L(ehbVar2.getWidth(), ehbVar2.getHeight());
                ehbVar2.requestLayout();
                return;
            case 2:
                chbVar.v.post(new bhb(chbVar, (byte) 3));
                return;
            default:
                chbVar.v.y = true;
                return;
        }
    }
}
