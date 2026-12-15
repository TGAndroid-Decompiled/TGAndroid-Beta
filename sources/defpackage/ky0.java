package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final lva b;

    public ky0(lva lvaVar, byte b) {
        this.a = b;
        this.b = lvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.a(true);
                return;
            case 1:
                lvaVar.a(true);
                return;
            case 2:
                lvaVar.a(true);
                return;
            case 3:
                if (!lvaVar.I && lvaVar.W) {
                    lvaVar.c();
                    return;
                }
                return;
            default:
                lvaVar.a(true);
                return;
        }
    }
}
