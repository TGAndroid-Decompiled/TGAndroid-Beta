package defpackage;
public final class k7a implements Runnable {
    public final byte a;
    public final p7a b;

    public k7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                p7aVar.Y0(true);
                return;
            case 1:
                p7aVar.d1(true, false);
                return;
            case 2:
                p7aVar.T0();
                return;
            case 3:
                p7aVar.d1(true, false);
                return;
            case 4:
                p7aVar.d1(true, false);
                return;
            case 5:
                p7aVar.d1(true, false);
                return;
            case 6:
                p7aVar.V1.clear();
                p7aVar.W1.clear();
                p7aVar.dismiss();
                return;
            default:
                p7aVar.dismiss();
                return;
        }
    }
}
