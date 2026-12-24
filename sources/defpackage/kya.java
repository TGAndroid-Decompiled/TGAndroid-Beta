package defpackage;
public final class kya implements Runnable {
    public final byte a;
    public final w0b b;
    public final int c;

    public kya(w0b w0bVar, int i, byte b) {
        this.a = b;
        this.b = w0bVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        w0b w0bVar = this.b;
        switch (b) {
            case 0:
                w0bVar.h.scrollBy(0, i);
                return;
            case 1:
                w0bVar.h.scrollBy(0, i);
                return;
            default:
                w0bVar.h.scrollBy(0, i);
                return;
        }
    }
}
