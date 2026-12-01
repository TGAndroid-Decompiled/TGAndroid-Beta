package defpackage;
public final class nua implements Runnable {
    public final byte a;
    public final oua b;
    public final int c;

    public nua(oua ouaVar, int i, byte b) {
        this.a = b;
        this.b = ouaVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oua ouaVar = this.b;
        switch (b) {
            case 0:
                ouaVar.post(new nua(ouaVar, i, (byte) 1));
                return;
            default:
                if (i == ouaVar.h) {
                    ouaVar.f = false;
                    ouaVar.d = true;
                    ouaVar.b();
                    return;
                }
                return;
        }
    }
}
