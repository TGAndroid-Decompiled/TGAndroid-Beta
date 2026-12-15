package defpackage;
public final class b2d implements Runnable {
    public final byte a;
    public final f2d b;

    public b2d(f2d f2dVar, byte b) {
        this.a = b;
        this.b = f2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f2d f2dVar = this.b;
        switch (b) {
            case 0:
                f2dVar.i();
                return;
            default:
                Runnable runnable = f2dVar.d0;
                f2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
