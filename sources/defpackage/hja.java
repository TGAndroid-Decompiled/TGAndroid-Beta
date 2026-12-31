package defpackage;
public final class hja implements Runnable {
    public final byte a;
    public final tla b;
    public final boolean c;

    public hja(tla tlaVar, boolean z, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    tlaVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    tlaVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
