package defpackage;
public final class rxa implements Runnable {
    public final byte a;
    public final a1b b;
    public final boolean c;

    public rxa(a1b a1bVar, boolean z, byte b) {
        this.a = b;
        this.b = a1bVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        a1b a1bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    a1bVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    a1bVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
