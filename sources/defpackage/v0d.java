package defpackage;
public final class v0d implements Runnable {
    public final byte a;
    public final a1d b;
    public final int c;

    public v0d(a1d a1dVar, int i, byte b) {
        this.a = b;
        this.b = a1dVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        a1d a1dVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new v0d(a1dVar, i, (byte) 2));
                return;
            case 1:
                bm.g3(new v0d(a1dVar, i, (byte) 3));
                return;
            case 2:
                a1dVar.c(i);
                return;
            default:
                a1dVar.a(i);
                return;
        }
    }
}
