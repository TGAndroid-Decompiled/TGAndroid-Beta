package defpackage;
public final class gja implements Runnable {
    public final byte a;
    public final hja b;

    public gja(hja hjaVar, byte b) {
        this.a = b;
        this.b = hjaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hja hjaVar = this.b;
        switch (b) {
            case 0:
                if (hjaVar.x) {
                    hjaVar.d();
                    return;
                }
                return;
            default:
                hjaVar.invalidateSelf();
                return;
        }
    }
}
