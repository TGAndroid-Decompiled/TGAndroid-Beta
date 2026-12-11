package defpackage;
public final class qc implements Runnable {
    public final byte a;
    public final rc b;

    public qc(rc rcVar, byte b) {
        this.a = b;
        this.b = rcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rc rcVar = this.b;
        switch (b) {
            case 0:
                rcVar.invalidateSelf();
                return;
            case 1:
            default:
                rcVar.a();
                return;
        }
    }
}
