package defpackage;
public final class axa implements Runnable {
    public final byte a;
    public final m0b b;
    public final boolean c;

    public axa(m0b m0bVar, boolean z, byte b) {
        this.a = b;
        this.b = m0bVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        m0b m0bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    m0bVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    m0bVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
