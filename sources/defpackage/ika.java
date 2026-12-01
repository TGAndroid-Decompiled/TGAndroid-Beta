package defpackage;
public final class ika implements Runnable {
    public final byte a;
    public final zma b;
    public final int c;

    public ika(zma zmaVar, int i, byte b) {
        this.a = b;
        this.b = zmaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zma zmaVar = this.b;
        switch (b) {
            case 0:
                zmaVar.h.scrollBy(0, i);
                return;
            case 1:
                zmaVar.h.scrollBy(0, i);
                return;
            default:
                zmaVar.h.scrollBy(0, i);
                return;
        }
    }
}
