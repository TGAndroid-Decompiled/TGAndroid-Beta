package defpackage;
public final class una implements Runnable {
    public final byte a;
    public final vna b;

    public una(vna vnaVar, byte b) {
        this.a = b;
        this.b = vnaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vna vnaVar = this.b;
        switch (b) {
            case 0:
                if (vnaVar.x) {
                    vnaVar.d();
                    return;
                }
                return;
            default:
                vnaVar.invalidateSelf();
                return;
        }
    }
}
