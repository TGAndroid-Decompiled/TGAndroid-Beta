package defpackage;
public final class aza implements Runnable {
    public final byte a;
    public final cza b;

    public aza(cza czaVar, byte b) {
        this.a = b;
        this.b = czaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cza czaVar = this.b;
        switch (b) {
            case 0:
                czaVar.U0 = false;
                if (!czaVar.X0 && czaVar.V0) {
                    czaVar.y(true);
                    return;
                }
                return;
            case 1:
                czaVar.U0 = false;
                return;
            case 2:
                czaVar.X0 = false;
                if (!czaVar.U0 && czaVar.V0) {
                    czaVar.y(true);
                    return;
                }
                return;
            default:
                czaVar.X0 = false;
                return;
        }
    }
}
