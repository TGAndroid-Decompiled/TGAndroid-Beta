package defpackage;
public final class c1d implements Runnable {
    public final byte a;
    public final d1d b;

    public c1d(d1d d1dVar, byte b) {
        this.a = b;
        this.b = d1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d1d d1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new c1d(d1dVar, (byte) 1));
                return;
            default:
                d1dVar.a();
                return;
        }
    }
}
