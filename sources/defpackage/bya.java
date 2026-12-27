package defpackage;
public final class bya implements Runnable {
    public final byte a;
    public final o0b b;
    public final int c;

    public bya(o0b o0bVar, int i, byte b) {
        this.a = b;
        this.b = o0bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        o0b o0bVar = this.b;
        switch (b) {
            case 0:
                o0bVar.h.scrollBy(0, i);
                return;
            case 1:
                o0bVar.h.scrollBy(0, i);
                return;
            default:
                o0bVar.h.scrollBy(0, i);
                return;
        }
    }
}
