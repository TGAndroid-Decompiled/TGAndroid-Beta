package defpackage;
public final class lpa implements Runnable {
    public final byte a;
    public final lra b;
    public final int c;

    public lpa(lra lraVar, int i, byte b) {
        this.a = b;
        this.b = lraVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lra lraVar = this.b;
        switch (b) {
            case 0:
                lraVar.h.scrollBy(0, i);
                return;
            case 1:
                lraVar.h.scrollBy(0, i);
                return;
            default:
                lraVar.h.scrollBy(0, i);
                return;
        }
    }
}
