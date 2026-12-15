package defpackage;
public final class apa implements Runnable {
    public final byte a;
    public final rsa b;
    public final boolean c;

    public apa(rsa rsaVar, boolean z, byte b) {
        this.a = b;
        this.b = rsaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        rsa rsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    rsaVar.p0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    rsaVar.t0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
