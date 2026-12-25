package defpackage;
public final class jxa implements Runnable {
    public final byte a;
    public final wza b;
    public final int c;

    public jxa(wza wzaVar, int i, byte b) {
        this.a = b;
        this.b = wzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wza wzaVar = this.b;
        switch (b) {
            case 0:
                wzaVar.h.scrollBy(0, i);
                return;
            case 1:
                wzaVar.h.scrollBy(0, i);
                return;
            default:
                wzaVar.h.scrollBy(0, i);
                return;
        }
    }
}
