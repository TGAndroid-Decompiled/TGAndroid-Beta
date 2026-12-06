package defpackage;
public final class r9a implements Runnable {
    public final byte a;
    public final w9a b;

    public r9a(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.Y0(true);
                return;
            case 1:
                w9aVar.d1(true, false);
                return;
            case 2:
                w9aVar.T0();
                return;
            case 3:
                w9aVar.d1(true, false);
                return;
            case 4:
                w9aVar.d1(true, false);
                return;
            case 5:
                w9aVar.d1(true, false);
                return;
            case 6:
                w9aVar.V1.clear();
                w9aVar.W1.clear();
                w9aVar.dismiss();
                return;
            default:
                w9aVar.dismiss();
                return;
        }
    }
}
