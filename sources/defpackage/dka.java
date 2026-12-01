package defpackage;
public final class dka implements Runnable {
    public final byte a;
    public final wma b;
    public final int c;

    public dka(wma wmaVar, int i, byte b) {
        this.a = b;
        this.b = wmaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wma wmaVar = this.b;
        switch (b) {
            case 0:
                wmaVar.h.scrollBy(0, i);
                return;
            case 1:
                wmaVar.h.scrollBy(0, i);
                return;
            default:
                wmaVar.h.scrollBy(0, i);
                return;
        }
    }
}
