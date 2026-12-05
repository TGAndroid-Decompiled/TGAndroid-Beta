package defpackage;
public final class ruc implements Runnable {
    public final byte a;
    public final wuc b;
    public final int c;

    public ruc(wuc wucVar, int i, byte b) {
        this.a = b;
        this.b = wucVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wuc wucVar = this.b;
        switch (b) {
            case 0:
                pl.e3(new ruc(wucVar, i, (byte) 2));
                return;
            case 1:
                pl.e3(new ruc(wucVar, i, (byte) 3));
                return;
            case 2:
                wucVar.c(i);
                return;
            default:
                wucVar.a(i);
                return;
        }
    }
}
