package defpackage;
public final class k6a implements Runnable {
    public final byte a;
    public final q6a b;

    public k6a(q6a q6aVar, byte b) {
        this.a = b;
        this.b = q6aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                q6aVar.Z0(true);
                return;
            case 1:
                q6aVar.e1(true, false);
                return;
            case 2:
                q6aVar.U0();
                return;
            case 3:
                q6aVar.e1(true, false);
                return;
            case 4:
                q6aVar.e1(true, false);
                return;
            case 5:
                q6aVar.e1(true, false);
                return;
            case 6:
                q6aVar.Y1.clear();
                q6aVar.Z1.clear();
                q6aVar.dismiss();
                return;
            default:
                q6aVar.dismiss();
                return;
        }
    }
}
