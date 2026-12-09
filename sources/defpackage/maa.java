package defpackage;
public final class maa implements Runnable {
    public final byte a;
    public final raa b;

    public maa(raa raaVar, byte b) {
        this.a = b;
        this.b = raaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                raaVar.Y0(true);
                return;
            case 1:
                raaVar.d1(true, false);
                return;
            case 2:
                raaVar.T0();
                return;
            case 3:
                raaVar.d1(true, false);
                return;
            case 4:
                raaVar.d1(true, false);
                return;
            case 5:
                raaVar.d1(true, false);
                return;
            case 6:
                raaVar.V1.clear();
                raaVar.W1.clear();
                raaVar.dismiss();
                return;
            default:
                raaVar.dismiss();
                return;
        }
    }
}
