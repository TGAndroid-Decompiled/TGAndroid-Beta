package defpackage;
public final class oc implements Runnable {
    public final byte a;
    public final pc b;

    public oc(pc pcVar, byte b) {
        this.a = b;
        this.b = pcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc pcVar = this.b;
        switch (b) {
            case 0:
                pcVar.invalidateSelf();
                return;
            case 1:
            default:
                pcVar.a();
                return;
        }
    }
}
