package defpackage;
public final class nba implements Runnable {
    public final byte a;
    public final sba b;

    public nba(sba sbaVar, byte b) {
        this.a = b;
        this.b = sbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                sbaVar.Y0(true);
                return;
            case 1:
                sbaVar.d1(true, false);
                return;
            case 2:
                sbaVar.T0();
                return;
            case 3:
                sbaVar.d1(true, false);
                return;
            case 4:
                sbaVar.d1(true, false);
                return;
            case 5:
                sbaVar.d1(true, false);
                return;
            case 6:
                sbaVar.V1.clear();
                sbaVar.W1.clear();
                sbaVar.dismiss();
                return;
            default:
                sbaVar.dismiss();
                return;
        }
    }
}
