package defpackage;
public final class aed implements Runnable {
    public final byte a;
    public final ded b;

    public aed(ded dedVar, byte b) {
        this.a = b;
        this.b = dedVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ded dedVar = this.b;
        switch (b) {
            case 0:
                dedVar.i();
                return;
            default:
                Runnable runnable = dedVar.g0;
                dedVar.g0 = null;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }
}
