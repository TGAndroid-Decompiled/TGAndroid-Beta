package defpackage;
public final class era implements Runnable {
    public final byte a;
    public final gra b;

    public era(gra graVar, byte b) {
        this.a = b;
        this.b = graVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gra graVar = this.b;
        switch (b) {
            case 0:
                graVar.W0 = false;
                if (!graVar.Z0 && graVar.X0) {
                    graVar.x(true);
                    return;
                }
                return;
            case 1:
                graVar.W0 = false;
                return;
            case 2:
                graVar.Z0 = false;
                if (!graVar.W0 && graVar.X0) {
                    graVar.x(true);
                    return;
                }
                return;
            default:
                graVar.Z0 = false;
                return;
        }
    }
}
