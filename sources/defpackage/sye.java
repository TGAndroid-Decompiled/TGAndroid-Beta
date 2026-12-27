package defpackage;
public final class sye implements Runnable {
    public final byte a;
    public final vye b;

    public sye(vye vyeVar, byte b) {
        this.a = b;
        this.b = vyeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vye vyeVar = this.b;
        switch (b) {
            case 0:
                vyeVar.i();
                return;
            default:
                Runnable runnable = vyeVar.g0;
                vyeVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
