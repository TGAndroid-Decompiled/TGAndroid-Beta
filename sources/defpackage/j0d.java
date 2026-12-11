package defpackage;
public final class j0d implements Runnable {
    public final byte a;
    public final m0d b;

    public j0d(m0d m0dVar, byte b) {
        this.a = b;
        this.b = m0dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m0d m0dVar = this.b;
        switch (b) {
            case 0:
                m0dVar.i();
                return;
            default:
                Runnable runnable = m0dVar.d0;
                m0dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
