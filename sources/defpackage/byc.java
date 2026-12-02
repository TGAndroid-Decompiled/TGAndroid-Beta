package defpackage;
public final class byc implements Runnable {
    public final byte a;
    public final fyc b;

    public byc(fyc fycVar, byte b) {
        this.a = b;
        this.b = fycVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fyc fycVar = this.b;
        switch (b) {
            case 0:
                fycVar.i();
                return;
            default:
                Runnable runnable = fycVar.d0;
                fycVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
