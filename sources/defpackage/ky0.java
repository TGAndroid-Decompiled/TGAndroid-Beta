package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final hva b;

    public ky0(hva hvaVar, byte b) {
        this.a = b;
        this.b = hvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hva hvaVar = this.b;
        switch (b) {
            case 0:
                hvaVar.a(true);
                return;
            case 1:
                hvaVar.a(true);
                return;
            case 2:
                hvaVar.a(true);
                return;
            case 3:
                if (!hvaVar.I && hvaVar.W) {
                    hvaVar.c();
                    return;
                }
                return;
            default:
                hvaVar.a(true);
                return;
        }
    }
}
