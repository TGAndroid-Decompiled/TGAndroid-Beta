package defpackage;
public final class g9a implements Runnable {
    public final byte a;
    public final l9a b;

    public g9a(l9a l9aVar, byte b) {
        this.a = b;
        this.b = l9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                l9aVar.Y0(true);
                return;
            case 1:
                l9aVar.d1(true, false);
                return;
            case 2:
                l9aVar.T0();
                return;
            case 3:
                l9aVar.d1(true, false);
                return;
            case 4:
                l9aVar.d1(true, false);
                return;
            case 5:
                l9aVar.d1(true, false);
                return;
            case 6:
                l9aVar.V1.clear();
                l9aVar.W1.clear();
                l9aVar.dismiss();
                return;
            default:
                l9aVar.dismiss();
                return;
        }
    }
}
