package defpackage;
public final class qcb implements Runnable {
    public final byte a;
    public final fdb b;

    public qcb(fdb fdbVar, byte b) {
        this.a = b;
        this.b = fdbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fdb fdbVar = this.b;
        switch (b) {
            case 0:
                fdbVar.j1.f();
                return;
            case 1:
                fdbVar.j1.f();
                return;
            case 2:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, false, false);
                return;
            case 3:
                xi7.s1(fdbVar.a).I3("stickers", fdbVar.B1, 1, null);
                return;
            default:
                fdbVar.dismiss();
                dy6.d0(fdbVar.a).i2(fdbVar.getContext(), fdbVar.I1, 1, fdbVar.B1, false, false);
                return;
        }
    }
}
