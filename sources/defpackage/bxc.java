package defpackage;
public final class bxc implements Runnable {
    public final byte a;
    public final fxc b;

    public bxc(fxc fxcVar, byte b) {
        this.a = b;
        this.b = fxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fxc fxcVar = this.b;
        switch (b) {
            case 0:
                fxcVar.i();
                return;
            default:
                Runnable runnable = fxcVar.d0;
                fxcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
