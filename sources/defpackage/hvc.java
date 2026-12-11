package defpackage;
public final class hvc implements Runnable {
    public final byte a;
    public final nvc b;
    public final int c;

    public hvc(nvc nvcVar, int i, byte b) {
        this.a = b;
        this.b = nvcVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nvc nvcVar = this.b;
        switch (b) {
            case 0:
                am.f3(new hvc(nvcVar, i, (byte) 2));
                return;
            case 1:
                am.f3(new hvc(nvcVar, i, (byte) 3));
                return;
            case 2:
                nvcVar.c(i);
                return;
            default:
                nvcVar.a(i);
                return;
        }
    }
}
