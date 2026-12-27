package defpackage;
public final class iya implements Runnable {
    public final byte a;
    public final s1b b;
    public final boolean c;

    public iya(s1b s1bVar, boolean z, byte b) {
        this.a = b;
        this.b = s1bVar;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    s1bVar.d0.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    s1bVar.h0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
