package defpackage;
public final class fsa implements Runnable {
    public final byte a;
    public final hsa b;

    public fsa(hsa hsaVar, byte b) {
        this.a = b;
        this.b = hsaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hsa hsaVar = this.b;
        switch (b) {
            case 0:
                hsaVar.W0 = false;
                if (!hsaVar.Z0 && hsaVar.X0) {
                    hsaVar.x(true);
                    return;
                }
                return;
            case 1:
                hsaVar.W0 = false;
                return;
            case 2:
                hsaVar.Z0 = false;
                if (!hsaVar.W0 && hsaVar.X0) {
                    hsaVar.x(true);
                    return;
                }
                return;
            default:
                hsaVar.Z0 = false;
                return;
        }
    }
}
