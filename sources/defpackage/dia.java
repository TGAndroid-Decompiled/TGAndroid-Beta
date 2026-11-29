package defpackage;
public final class dia implements Runnable {
    public final byte a;
    public final uka b;
    public final int c;

    public dia(uka ukaVar, int i, byte b) {
        this.a = b;
        this.b = ukaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        uka ukaVar = this.b;
        switch (b) {
            case 0:
                ukaVar.h.scrollBy(0, i);
                return;
            case 1:
                ukaVar.h.scrollBy(0, i);
                return;
            default:
                ukaVar.h.scrollBy(0, i);
                return;
        }
    }
}
