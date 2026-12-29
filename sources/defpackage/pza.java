package defpackage;
public final class pza implements Runnable {
    public final byte a;
    public final qza b;
    public final int c;

    public pza(qza qzaVar, int i, byte b) {
        this.a = b;
        this.b = qzaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qza qzaVar = this.b;
        switch (b) {
            case 0:
                qzaVar.post(new pza(qzaVar, i, (byte) 1));
                return;
            default:
                if (i == qzaVar.h) {
                    qzaVar.f = false;
                    qzaVar.d = true;
                    qzaVar.b();
                    return;
                }
                return;
        }
    }
}
