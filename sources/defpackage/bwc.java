package defpackage;
public final class bwc implements Runnable {
    public final byte a;
    public final ewc b;

    public bwc(ewc ewcVar, byte b) {
        this.a = b;
        this.b = ewcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ewc ewcVar = this.b;
        switch (b) {
            case 0:
                ewcVar.i();
                return;
            default:
                Runnable runnable = ewcVar.d0;
                ewcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
