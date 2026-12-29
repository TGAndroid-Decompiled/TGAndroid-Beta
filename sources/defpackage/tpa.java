package defpackage;
public final class tpa implements Runnable {
    public final byte a;
    public final nsa b;
    public final boolean c;

    public tpa(nsa nsaVar, boolean z, byte b) {
        this.a = b;
        this.b = nsaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        nsa nsaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    nsaVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    nsaVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
