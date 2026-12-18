package defpackage;
public final class twa implements Runnable {
    public final byte a;
    public final hza b;
    public final int c;

    public twa(hza hzaVar, int i, byte b) {
        this.a = b;
        this.b = hzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hza hzaVar = this.b;
        switch (b) {
            case 0:
                hzaVar.h.scrollBy(0, i);
                return;
            case 1:
                hzaVar.h.scrollBy(0, i);
                return;
            default:
                hzaVar.h.scrollBy(0, i);
                return;
        }
    }
}
