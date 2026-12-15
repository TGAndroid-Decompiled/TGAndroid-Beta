package defpackage;
public final class jba implements Runnable {
    public final byte a;
    public final oba b;

    public jba(oba obaVar, byte b) {
        this.a = b;
        this.b = obaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                obaVar.Y0(true);
                return;
            case 1:
                obaVar.d1(true, false);
                return;
            case 2:
                obaVar.T0();
                return;
            case 3:
                obaVar.d1(true, false);
                return;
            case 4:
                obaVar.d1(true, false);
                return;
            case 5:
                obaVar.d1(true, false);
                return;
            case 6:
                obaVar.V1.clear();
                obaVar.W1.clear();
                obaVar.dismiss();
                return;
            default:
                obaVar.dismiss();
                return;
        }
    }
}
