package defpackage;
public final class ija implements Runnable {
    public final byte a;
    public final nja b;

    public ija(nja njaVar, byte b) {
        this.a = b;
        this.b = njaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                njaVar.Y0(true);
                return;
            case 1:
                njaVar.d1(true, false);
                return;
            case 2:
                njaVar.T0();
                return;
            case 3:
                njaVar.d1(true, false);
                return;
            case 4:
                njaVar.d1(true, false);
                return;
            case 5:
                njaVar.d1(true, false);
                return;
            case 6:
                njaVar.Y1.clear();
                njaVar.Z1.clear();
                njaVar.dismiss();
                return;
            default:
                njaVar.dismiss();
                return;
        }
    }
}
