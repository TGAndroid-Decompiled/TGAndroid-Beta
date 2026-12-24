package defpackage;
public final class rya implements Runnable {
    public final byte a;
    public final a2b b;
    public final boolean c;

    public rya(a2b a2bVar, boolean z, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a2bVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    a2bVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
