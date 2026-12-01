package defpackage;
public final class j7a implements Runnable {
    public final byte a;
    public final o7a b;

    public j7a(o7a o7aVar, byte b) {
        this.a = b;
        this.b = o7aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                o7aVar.Y0(true);
                return;
            case 1:
                o7aVar.d1(true, false);
                return;
            case 2:
                o7aVar.T0();
                return;
            case 3:
                o7aVar.d1(true, false);
                return;
            case 4:
                o7aVar.d1(true, false);
                return;
            case 5:
                o7aVar.d1(true, false);
                return;
            case 6:
                o7aVar.V1.clear();
                o7aVar.W1.clear();
                o7aVar.dismiss();
                return;
            default:
                o7aVar.dismiss();
                return;
        }
    }
}
