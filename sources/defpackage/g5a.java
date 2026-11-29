package defpackage;
public final class g5a implements Runnable {
    public final byte a;
    public final l5a b;

    public g5a(l5a l5aVar, byte b) {
        this.a = b;
        this.b = l5aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                l5aVar.e1(true);
                return;
            case 1:
                l5aVar.j1(true, false);
                return;
            case 2:
                l5aVar.Z0();
                return;
            case 3:
                l5aVar.j1(true, false);
                return;
            case 4:
                l5aVar.j1(true, false);
                return;
            case 5:
                l5aVar.j1(true, false);
                return;
            case 6:
                l5aVar.Z1.clear();
                l5aVar.a2.clear();
                l5aVar.dismiss();
                return;
            default:
                l5aVar.dismiss();
                return;
        }
    }
}
