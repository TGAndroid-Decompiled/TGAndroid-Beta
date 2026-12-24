package defpackage;
public final class bla implements Runnable {
    public final byte a;
    public final gla b;

    public bla(gla glaVar, byte b) {
        this.a = b;
        this.b = glaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                glaVar.Z0(true);
                return;
            case 1:
                glaVar.e1(true, false);
                return;
            case 2:
                glaVar.U0();
                return;
            case 3:
                glaVar.e1(true, false);
                return;
            case 4:
                glaVar.e1(true, false);
                return;
            case 5:
                glaVar.e1(true, false);
                return;
            case 6:
                glaVar.Y1.clear();
                glaVar.Z1.clear();
                glaVar.dismiss();
                return;
            default:
                glaVar.dismiss();
                return;
        }
    }
}
