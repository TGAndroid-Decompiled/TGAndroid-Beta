package defpackage;
public final class kva implements Runnable {
    public final byte a;
    public final lva b;
    public final int c;

    public kva(lva lvaVar, int i, byte b) {
        this.a = b;
        this.b = lvaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lva lvaVar = this.b;
        switch (b) {
            case 0:
                lvaVar.post(new kva(lvaVar, i, (byte) 1));
                return;
            default:
                if (i == lvaVar.h) {
                    lvaVar.f = false;
                    lvaVar.d = true;
                    lvaVar.b();
                    return;
                }
                return;
        }
    }
}
