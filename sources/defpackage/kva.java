package defpackage;
public final class kva implements Runnable {
    public final byte a;
    public final lva b;

    public kva(lva lvaVar, byte b) {
        this.a = b;
        this.b = lvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                if (lvaVar.x) {
                    lvaVar.d();
                    return;
                }
                return;
            default:
                lvaVar.invalidateSelf();
                return;
        }
    }
}
