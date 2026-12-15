package defpackage;
public final class iza implements Runnable {
    public final byte a;
    public final kza b;
    public final int c;

    public iza(kza kzaVar, int i, byte b) {
        this.a = b;
        this.b = kzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kza kzaVar = this.b;
        switch (b) {
            case 0:
                kzaVar.post(new iza(kzaVar, i, (byte) 1));
                return;
            default:
                if (i == kzaVar.h) {
                    kzaVar.f = false;
                    kzaVar.d = true;
                    kzaVar.b();
                    return;
                }
                return;
        }
    }
}
