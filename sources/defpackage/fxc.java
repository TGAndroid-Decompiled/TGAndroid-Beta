package defpackage;
public final class fxc implements Runnable {
    public final byte a;
    public final jxc b;

    public fxc(jxc jxcVar, byte b) {
        this.a = b;
        this.b = jxcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jxc jxcVar = this.b;
        switch (b) {
            case 0:
                jxcVar.i();
                return;
            default:
                Runnable runnable = jxcVar.d0;
                jxcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
