package defpackage;
public final class chb implements Runnable {
    public final byte a;
    public final dhb b;

    public chb(dhb dhbVar, byte b) {
        this.a = b;
        this.b = dhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dhb dhbVar = this.b;
        switch (b) {
            case 0:
                ehb ehbVar = dhbVar.v;
                ehbVar.s = 0;
                ehbVar.requestLayout();
                fhb fhbVar = ehbVar.L;
                fhbVar.L(fhbVar.getWidth(), fhbVar.getHeight());
                fhbVar.requestLayout();
                return;
            case 1:
                ehb ehbVar2 = dhbVar.v;
                ehbVar2.s = 0;
                ehbVar2.requestLayout();
                fhb fhbVar2 = ehbVar2.L;
                fhbVar2.L(fhbVar2.getWidth(), fhbVar2.getHeight());
                fhbVar2.requestLayout();
                return;
            case 2:
                dhbVar.v.post(new chb(dhbVar, (byte) 3));
                return;
            default:
                dhbVar.v.y = true;
                return;
        }
    }
}
