package defpackage;
public final class fza implements Runnable {
    public final byte a;
    public final hza b;
    public final int c;

    public fza(hza hzaVar, int i, byte b) {
        this.a = b;
        this.b = hzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hza hzaVar = this.b;
        switch (b) {
            case 0:
                hzaVar.post(new fza(hzaVar, i, (byte) 1));
                return;
            default:
                if (i == hzaVar.h) {
                    hzaVar.f = false;
                    hzaVar.d = true;
                    hzaVar.b();
                    return;
                }
                return;
        }
    }
}
