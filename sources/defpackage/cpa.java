package defpackage;
public final class cpa implements Runnable {
    public final byte a;
    public final tsa b;
    public final boolean c;

    public cpa(tsa tsaVar, boolean z, byte b) {
        this.a = b;
        this.b = tsaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        tsa tsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    tsaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    tsaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
