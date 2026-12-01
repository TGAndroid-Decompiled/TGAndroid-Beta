package defpackage;
public final class isa implements Runnable {
    public final byte a;
    public final ksa b;

    public isa(ksa ksaVar, byte b) {
        this.a = b;
        this.b = ksaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ksa ksaVar = this.b;
        switch (b) {
            case 0:
                ksaVar.W0 = false;
                if (!ksaVar.Z0 && ksaVar.X0) {
                    ksaVar.x(true);
                    return;
                }
                return;
            case 1:
                ksaVar.W0 = false;
                return;
            case 2:
                ksaVar.Z0 = false;
                if (!ksaVar.W0 && ksaVar.X0) {
                    ksaVar.x(true);
                    return;
                }
                return;
            default:
                ksaVar.Z0 = false;
                return;
        }
    }
}
