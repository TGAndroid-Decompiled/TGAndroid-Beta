package defpackage;
public final class jsa implements Runnable {
    public final byte a;
    public final lsa b;

    public jsa(lsa lsaVar, byte b) {
        this.a = b;
        this.b = lsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lsa lsaVar = this.b;
        switch (b) {
            case 0:
                lsaVar.W0 = false;
                if (!lsaVar.Z0 && lsaVar.X0) {
                    lsaVar.x(true);
                    return;
                }
                return;
            case 1:
                lsaVar.W0 = false;
                return;
            case 2:
                lsaVar.Z0 = false;
                if (!lsaVar.W0 && lsaVar.X0) {
                    lsaVar.x(true);
                    return;
                }
                return;
            default:
                lsaVar.Z0 = false;
                return;
        }
    }
}
