package defpackage;
public final class mbb implements Runnable {
    public final byte a;
    public final zbb b;

    public mbb(zbb zbbVar, byte b) {
        this.a = b;
        this.b = zbbVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zbb zbbVar = this.b;
        switch (b) {
            case 0:
                zbbVar.j1.f();
                return;
            case 1:
                zbbVar.j1.f();
                return;
            case 2:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, false, false);
                return;
            case 3:
                kh7.s1(zbbVar.a).I3("stickers", zbbVar.B1, 1, null);
                return;
            default:
                zbbVar.dismiss();
                sw6.d0(zbbVar.a).i2(zbbVar.getContext(), zbbVar.I1, 1, zbbVar.B1, false, false);
                return;
        }
    }
}
