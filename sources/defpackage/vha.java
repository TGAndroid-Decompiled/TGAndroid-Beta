package defpackage;
public final class vha implements Runnable {
    public final byte a;
    public final nka b;
    public final int c;

    public vha(nka nkaVar, int i, byte b) {
        this.a = b;
        this.b = nkaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nka nkaVar = this.b;
        switch (b) {
            case 0:
                nkaVar.h.scrollBy(0, i);
                return;
            case 1:
                nkaVar.h.scrollBy(0, i);
                return;
            default:
                nkaVar.h.scrollBy(0, i);
                return;
        }
    }
}
