package defpackage;
public final class g6a implements Runnable {
    public final byte a;
    public final l6a b;

    public g6a(l6a l6aVar, byte b) {
        this.a = b;
        this.b = l6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                l6aVar.e1(true);
                return;
            case 1:
                l6aVar.j1(true, false);
                return;
            case 2:
                l6aVar.Z0();
                return;
            case 3:
                l6aVar.j1(true, false);
                return;
            case 4:
                l6aVar.j1(true, false);
                return;
            case 5:
                l6aVar.j1(true, false);
                return;
            case 6:
                l6aVar.Z1.clear();
                l6aVar.a2.clear();
                l6aVar.dismiss();
                return;
            default:
                l6aVar.dismiss();
                return;
        }
    }
}
