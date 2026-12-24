package defpackage;
public final class vnb implements Runnable {
    public final byte a;
    public final iob b;

    public vnb(iob iobVar, byte b) {
        this.a = b;
        this.b = iobVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iob iobVar = this.b;
        switch (b) {
            case 0:
                iobVar.m1.f();
                return;
            case 1:
                iobVar.m1.f();
                return;
            case 2:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, false, false);
                return;
            case 3:
                pq7.v1(iobVar.a).M3("stickers", iobVar.E1, 1, null);
                return;
            default:
                iobVar.dismiss();
                x57.e0(iobVar.a).j2(iobVar.getContext(), iobVar.L1, 1, iobVar.E1, false, false);
                return;
        }
    }
}
