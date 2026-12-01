package defpackage;
public final class g7a implements Runnable {
    public final byte a;
    public final l7a b;

    public g7a(l7a l7aVar, byte b) {
        this.a = b;
        this.b = l7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                l7aVar.Y0(true);
                return;
            case 1:
                l7aVar.d1(true, false);
                return;
            case 2:
                l7aVar.T0();
                return;
            case 3:
                l7aVar.d1(true, false);
                return;
            case 4:
                l7aVar.d1(true, false);
                return;
            case 5:
                l7aVar.d1(true, false);
                return;
            case 6:
                l7aVar.V1.clear();
                l7aVar.W1.clear();
                l7aVar.dismiss();
                return;
            default:
                l7aVar.dismiss();
                return;
        }
    }
}
