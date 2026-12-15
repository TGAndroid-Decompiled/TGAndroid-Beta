package defpackage;
public final class k2d implements Runnable {
    public final byte a;
    public final o2d b;

    public k2d(o2d o2dVar, byte b) {
        this.a = b;
        this.b = o2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o2d o2dVar = this.b;
        switch (b) {
            case 0:
                o2dVar.i();
                return;
            default:
                Runnable runnable = o2dVar.d0;
                o2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
