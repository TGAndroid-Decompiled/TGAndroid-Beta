package defpackage;
public final class cga implements Runnable {
    public final byte a;
    public final dga b;

    public cga(dga dgaVar, byte b) {
        this.a = b;
        this.b = dgaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dga dgaVar = this.b;
        switch (b) {
            case 0:
                if (dgaVar.x) {
                    dgaVar.d();
                    return;
                }
                return;
            default:
                dgaVar.invalidateSelf();
                return;
        }
    }
}
