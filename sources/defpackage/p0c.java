package defpackage;
public final class p0c implements Runnable {
    public final byte a;
    public final y0c b;

    public p0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.b(false);
                return;
            case 1:
                y0cVar.c();
                return;
            default:
                y0cVar.b(false);
                return;
        }
    }
}
