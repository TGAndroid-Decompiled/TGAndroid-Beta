package defpackage;
public final class fga implements Runnable {
    public final byte a;
    public final gga b;

    public fga(gga ggaVar, byte b) {
        this.a = b;
        this.b = ggaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gga ggaVar = this.b;
        switch (b) {
            case 0:
                if (ggaVar.x) {
                    ggaVar.d();
                    return;
                }
                return;
            default:
                ggaVar.invalidateSelf();
                return;
        }
    }
}
