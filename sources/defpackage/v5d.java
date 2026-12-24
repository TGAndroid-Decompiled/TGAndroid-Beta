package defpackage;
public final class v5d implements Runnable {
    public final byte a;
    public final y5d b;

    public v5d(y5d y5dVar, byte b) {
        this.a = b;
        this.b = y5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y5d y5dVar = this.b;
        switch (b) {
            case 0:
                y5dVar.i();
                return;
            default:
                Runnable runnable = y5dVar.d0;
                y5dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
