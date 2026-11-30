package defpackage;
public final class mta implements Runnable {
    public final byte a;
    public final nta b;
    public final int c;

    public mta(nta ntaVar, int i, byte b) {
        this.a = b;
        this.b = ntaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nta ntaVar = this.b;
        switch (b) {
            case 0:
                ntaVar.post(new mta(ntaVar, i, (byte) 1));
                return;
            default:
                if (i == ntaVar.h) {
                    ntaVar.f = false;
                    ntaVar.d = true;
                    ntaVar.b();
                    return;
                }
                return;
        }
    }
}
