package defpackage;
public final class r0d implements Runnable {
    public final byte a;
    public final v0d b;

    public r0d(v0d v0dVar, byte b) {
        this.a = b;
        this.b = v0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v0d v0dVar = this.b;
        switch (b) {
            case 0:
                v0dVar.i();
                return;
            default:
                Runnable runnable = v0dVar.d0;
                v0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
