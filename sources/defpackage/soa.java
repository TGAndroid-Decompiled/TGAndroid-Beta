package defpackage;
public final class soa implements Runnable {
    public final byte a;
    public final kra b;
    public final int c;

    public soa(kra kraVar, int i, byte b) {
        this.a = b;
        this.b = kraVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kra kraVar = this.b;
        switch (b) {
            case 0:
                kraVar.h.scrollBy(0, i);
                return;
            case 1:
                kraVar.h.scrollBy(0, i);
                return;
            default:
                kraVar.h.scrollBy(0, i);
                return;
        }
    }
}
