package defpackage;
public final class avc implements Runnable {
    public final byte a;
    public final evc b;

    public avc(evc evcVar, byte b) {
        this.a = b;
        this.b = evcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        evc evcVar = this.b;
        switch (b) {
            case 0:
                evcVar.i();
                return;
            default:
                Runnable runnable = evcVar.d0;
                evcVar.d0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
