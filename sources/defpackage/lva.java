package defpackage;
public final class lva implements Runnable {
    public final byte a;
    public final nva b;

    public lva(nva nvaVar, byte b) {
        this.a = b;
        this.b = nvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nva nvaVar = this.b;
        switch (b) {
            case 0:
                nvaVar.X0 = false;
                if (!nvaVar.a1 && nvaVar.Y0) {
                    nvaVar.y(true);
                    return;
                }
                return;
            case 1:
                nvaVar.X0 = false;
                return;
            case 2:
                nvaVar.a1 = false;
                if (!nvaVar.X0 && nvaVar.Y0) {
                    nvaVar.y(true);
                    return;
                }
                return;
            default:
                nvaVar.a1 = false;
                return;
        }
    }
}
