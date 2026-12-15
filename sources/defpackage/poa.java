package defpackage;
public final class poa implements Runnable {
    public final byte a;
    public final gra b;
    public final int c;

    public poa(gra graVar, int i, byte b) {
        this.a = b;
        this.b = graVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gra graVar = this.b;
        switch (b) {
            case 0:
                graVar.h.scrollBy(0, i);
                return;
            case 1:
                graVar.h.scrollBy(0, i);
                return;
            default:
                graVar.h.scrollBy(0, i);
                return;
        }
    }
}
