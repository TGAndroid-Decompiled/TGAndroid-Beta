package defpackage;
public final class jva implements Runnable {
    public final byte a;
    public final kva b;
    public final int c;

    public jva(kva kvaVar, int i, byte b) {
        this.a = b;
        this.b = kvaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kva kvaVar = this.b;
        switch (b) {
            case 0:
                kvaVar.post(new jva(kvaVar, i, (byte) 1));
                return;
            default:
                if (i == kvaVar.h) {
                    kvaVar.f = false;
                    kvaVar.d = true;
                    kvaVar.b();
                    return;
                }
                return;
        }
    }
}
