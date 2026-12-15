package defpackage;
public final class m2d implements Runnable {
    public final byte a;
    public final q2d b;

    public m2d(q2d q2dVar, byte b) {
        this.a = b;
        this.b = q2dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q2d q2dVar = this.b;
        switch (b) {
            case 0:
                q2dVar.i();
                return;
            default:
                Runnable runnable = q2dVar.d0;
                q2dVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
