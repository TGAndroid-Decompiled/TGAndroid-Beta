package defpackage;
public final class p2d implements Runnable {
    public final byte a;
    public final t2d b;

    public p2d(t2d t2dVar, byte b) {
        this.a = b;
        this.b = t2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t2d t2dVar = this.b;
        switch (b) {
            case 0:
                t2dVar.i();
                return;
            default:
                Runnable runnable = t2dVar.d0;
                t2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
