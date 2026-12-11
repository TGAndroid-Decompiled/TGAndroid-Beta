package defpackage;
public final class nna implements Runnable {
    public final byte a;
    public final era b;
    public final boolean c;

    public nna(era eraVar, boolean z, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        era eraVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    eraVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    eraVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
