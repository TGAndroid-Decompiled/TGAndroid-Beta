package defpackage;
public final class mba implements Runnable {
    public final byte a;
    public final rba b;

    public mba(rba rbaVar, byte b) {
        this.a = b;
        this.b = rbaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                rbaVar.Y0(true);
                return;
            case 1:
                rbaVar.d1(true, false);
                return;
            case 2:
                rbaVar.T0();
                return;
            case 3:
                rbaVar.d1(true, false);
                return;
            case 4:
                rbaVar.d1(true, false);
                return;
            case 5:
                rbaVar.d1(true, false);
                return;
            case 6:
                rbaVar.V1.clear();
                rbaVar.W1.clear();
                rbaVar.dismiss();
                return;
            default:
                rbaVar.dismiss();
                return;
        }
    }
}
