package defpackage;
public final class rfb implements Runnable {
    public final byte a;
    public final sfb b;

    public rfb(sfb sfbVar, byte b) {
        this.a = b;
        this.b = sfbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sfb sfbVar = this.b;
        switch (b) {
            case 0:
                tfb tfbVar = sfbVar.v;
                tfbVar.s = 0;
                tfbVar.requestLayout();
                ufb ufbVar = tfbVar.L;
                ufbVar.L(ufbVar.getWidth(), ufbVar.getHeight());
                ufbVar.requestLayout();
                return;
            case 1:
                tfb tfbVar2 = sfbVar.v;
                tfbVar2.s = 0;
                tfbVar2.requestLayout();
                ufb ufbVar2 = tfbVar2.L;
                ufbVar2.L(ufbVar2.getWidth(), ufbVar2.getHeight());
                ufbVar2.requestLayout();
                return;
            case 2:
                sfbVar.v.post(new rfb(sfbVar, (byte) 3));
                return;
            default:
                sfbVar.v.y = true;
                return;
        }
    }
}
