package defpackage;
public final class t0d implements Runnable {
    public final byte a;
    public final u0d b;

    public t0d(u0d u0dVar, byte b) {
        this.a = b;
        this.b = u0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u0d u0dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new t0d(u0dVar, (byte) 1));
                return;
            default:
                u0dVar.a();
                return;
        }
    }
}
