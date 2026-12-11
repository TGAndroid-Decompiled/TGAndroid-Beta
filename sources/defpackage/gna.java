package defpackage;
public final class gna implements Runnable {
    public final byte a;
    public final ypa b;
    public final int c;

    public gna(ypa ypaVar, int i, byte b) {
        this.a = b;
        this.b = ypaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ypa ypaVar = this.b;
        switch (b) {
            case 0:
                ypaVar.h.scrollBy(0, i);
                return;
            case 1:
                ypaVar.h.scrollBy(0, i);
                return;
            default:
                ypaVar.h.scrollBy(0, i);
                return;
        }
    }
}
