package defpackage;
public final class ffa implements Runnable {
    public final byte a;
    public final gfa b;

    public ffa(gfa gfaVar, byte b) {
        this.a = b;
        this.b = gfaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gfa gfaVar = this.b;
        switch (b) {
            case 0:
                if (gfaVar.x) {
                    gfaVar.d();
                    return;
                }
                return;
            default:
                gfaVar.invalidateSelf();
                return;
        }
    }
}
