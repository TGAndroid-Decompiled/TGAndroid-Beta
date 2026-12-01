package defpackage;
public final class exc implements Runnable {
    public final byte a;
    public final ixc b;

    public exc(ixc ixcVar, byte b) {
        this.a = b;
        this.b = ixcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ixc ixcVar = this.b;
        switch (b) {
            case 0:
                ixcVar.i();
                return;
            default:
                Runnable runnable = ixcVar.d0;
                ixcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
