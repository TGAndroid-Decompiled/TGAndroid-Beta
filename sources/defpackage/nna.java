package defpackage;
public final class nna implements Runnable {
    public final byte a;
    public final eqa b;
    public final int c;

    public nna(eqa eqaVar, int i, byte b) {
        this.a = b;
        this.b = eqaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        eqa eqaVar = this.b;
        switch (b) {
            case 0:
                eqaVar.h.scrollBy(0, i);
                return;
            case 1:
                eqaVar.h.scrollBy(0, i);
                return;
            default:
                eqaVar.h.scrollBy(0, i);
                return;
        }
    }
}
