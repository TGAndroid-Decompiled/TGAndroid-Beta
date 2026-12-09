package defpackage;
public final class uab implements Runnable {
    public final byte a;
    public final vab b;

    public uab(vab vabVar, byte b) {
        this.a = b;
        this.b = vabVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vab vabVar = this.b;
        switch (b) {
            case 0:
                vabVar.b();
                return;
            default:
                vabVar.b();
                return;
        }
    }
}
