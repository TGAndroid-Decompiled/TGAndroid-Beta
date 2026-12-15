package defpackage;
public final class ehb implements Runnable {
    public final byte a;
    public final fhb b;

    public ehb(fhb fhbVar, byte b) {
        this.a = b;
        this.b = fhbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fhb fhbVar = this.b;
        switch (b) {
            case 0:
                ghb ghbVar = fhbVar.v;
                ghbVar.s = 0;
                ghbVar.requestLayout();
                hhb hhbVar = ghbVar.L;
                hhbVar.L(hhbVar.getWidth(), hhbVar.getHeight());
                hhbVar.requestLayout();
                return;
            case 1:
                ghb ghbVar2 = fhbVar.v;
                ghbVar2.s = 0;
                ghbVar2.requestLayout();
                hhb hhbVar2 = ghbVar2.L;
                hhbVar2.L(hhbVar2.getWidth(), hhbVar2.getHeight());
                hhbVar2.requestLayout();
                return;
            case 2:
                fhbVar.v.post(new ehb(fhbVar, (byte) 3));
                return;
            default:
                fhbVar.v.y = true;
                return;
        }
    }
}
