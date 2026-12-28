package defpackage;
public final class qna implements Runnable {
    public final byte a;
    public final spa b;
    public final int c;

    public qna(spa spaVar, int i, byte b) {
        this.a = b;
        this.b = spaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        spa spaVar = this.b;
        switch (b) {
            case 0:
                spaVar.h.scrollBy(0, i);
                return;
            case 1:
                spaVar.h.scrollBy(0, i);
                return;
            default:
                spaVar.h.scrollBy(0, i);
                return;
        }
    }
}
