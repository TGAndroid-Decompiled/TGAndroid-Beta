package defpackage;
public final class g1d implements Runnable {
    public final byte a;
    public final h1d b;

    public g1d(h1d h1dVar, byte b) {
        this.a = b;
        this.b = h1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h1d h1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new g1d(h1dVar, (byte) 1));
                return;
            default:
                h1dVar.a();
                return;
        }
    }
}
