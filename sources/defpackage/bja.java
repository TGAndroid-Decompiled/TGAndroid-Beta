package defpackage;
public final class bja implements Runnable {
    public final byte a;
    public final tla b;
    public final int c;

    public bja(tla tlaVar, int i, byte b) {
        this.a = b;
        this.b = tlaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        tla tlaVar = this.b;
        switch (b) {
            case 0:
                tlaVar.h.scrollBy(0, i);
                return;
            case 1:
                tlaVar.h.scrollBy(0, i);
                return;
            default:
                tlaVar.h.scrollBy(0, i);
                return;
        }
    }
}
