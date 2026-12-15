package defpackage;
public final class voa implements Runnable {
    public final byte a;
    public final nra b;
    public final int c;

    public voa(nra nraVar, int i, byte b) {
        this.a = b;
        this.b = nraVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nra nraVar = this.b;
        switch (b) {
            case 0:
                nraVar.h.scrollBy(0, i);
                return;
            case 1:
                nraVar.h.scrollBy(0, i);
                return;
            default:
                nraVar.h.scrollBy(0, i);
                return;
        }
    }
}
