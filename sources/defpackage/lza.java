package defpackage;
public final class lza implements Runnable {
    public final byte a;
    public final nza b;
    public final int c;

    public lza(nza nzaVar, int i, byte b) {
        this.a = b;
        this.b = nzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nza nzaVar = this.b;
        switch (b) {
            case 0:
                nzaVar.post(new lza(nzaVar, i, (byte) 1));
                return;
            default:
                if (i == nzaVar.h) {
                    nzaVar.f = false;
                    nzaVar.d = true;
                    nzaVar.b();
                    return;
                }
                return;
        }
    }
}
