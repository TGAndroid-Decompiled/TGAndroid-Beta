package defpackage;
public final class pba implements Runnable {
    public final byte a;
    public final uba b;

    public pba(uba ubaVar, byte b) {
        this.a = b;
        this.b = ubaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                ubaVar.Y0(true);
                return;
            case 1:
                ubaVar.d1(true, false);
                return;
            case 2:
                ubaVar.T0();
                return;
            case 3:
                ubaVar.d1(true, false);
                return;
            case 4:
                ubaVar.d1(true, false);
                return;
            case 5:
                ubaVar.d1(true, false);
                return;
            case 6:
                ubaVar.V1.clear();
                ubaVar.W1.clear();
                ubaVar.dismiss();
                return;
            default:
                ubaVar.dismiss();
                return;
        }
    }
}
