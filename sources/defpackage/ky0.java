package defpackage;
public final class ky0 implements Runnable {
    public final byte a;
    public final kva b;

    public ky0(kva kvaVar, byte b) {
        this.a = b;
        this.b = kvaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kva kvaVar = this.b;
        switch (b) {
            case 0:
                kvaVar.a(true);
                return;
            case 1:
                kvaVar.a(true);
                return;
            case 2:
                kvaVar.a(true);
                return;
            case 3:
                if (!kvaVar.I && kvaVar.W) {
                    kvaVar.c();
                    return;
                }
                return;
            default:
                kvaVar.a(true);
                return;
        }
    }
}
