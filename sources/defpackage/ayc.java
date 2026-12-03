package defpackage;
public final class ayc implements Runnable {
    public final byte a;
    public final eyc b;

    public ayc(eyc eycVar, byte b) {
        this.a = b;
        this.b = eycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eyc eycVar = this.b;
        switch (b) {
            case 0:
                eycVar.i();
                return;
            default:
                Runnable runnable = eycVar.d0;
                eycVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
