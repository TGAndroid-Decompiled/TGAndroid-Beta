package defpackage;
public final class fqa implements Runnable {
    public final byte a;
    public final hqa b;

    public fqa(hqa hqaVar, byte b) {
        this.a = b;
        this.b = hqaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hqa hqaVar = this.b;
        switch (b) {
            case 0:
                hqaVar.W0 = false;
                if (!hqaVar.Z0 && hqaVar.X0) {
                    hqaVar.x(true);
                    return;
                }
                return;
            case 1:
                hqaVar.W0 = false;
                return;
            case 2:
                hqaVar.Z0 = false;
                if (!hqaVar.W0 && hqaVar.X0) {
                    hqaVar.x(true);
                    return;
                }
                return;
            default:
                hqaVar.Z0 = false;
                return;
        }
    }
}
