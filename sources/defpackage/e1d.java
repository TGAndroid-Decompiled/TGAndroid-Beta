package defpackage;
public final class e1d implements Runnable {
    public final byte a;
    public final f1d b;

    public e1d(f1d f1dVar, byte b) {
        this.a = b;
        this.b = f1dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f1d f1dVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new e1d(f1dVar, (byte) 1));
                return;
            default:
                f1dVar.a();
                return;
        }
    }
}
