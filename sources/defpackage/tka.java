package defpackage;
public final class tka implements Runnable {
    public final byte a;
    public final yka b;

    public tka(yka ykaVar, byte b) {
        this.a = b;
        this.b = ykaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yka ykaVar = this.b;
        switch (b) {
            case 0:
                ykaVar.Z0(true);
                return;
            case 1:
                ykaVar.e1(true, false);
                return;
            case 2:
                ykaVar.U0();
                return;
            case 3:
                ykaVar.e1(true, false);
                return;
            case 4:
                ykaVar.e1(true, false);
                return;
            case 5:
                ykaVar.e1(true, false);
                return;
            case 6:
                ykaVar.Y1.clear();
                ykaVar.Z1.clear();
                ykaVar.dismiss();
                return;
            default:
                ykaVar.dismiss();
                return;
        }
    }
}
