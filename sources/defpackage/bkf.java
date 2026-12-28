package defpackage;
public final class bkf implements Runnable {
    public final byte a;
    public final gkf b;
    public final int c;

    public bkf(gkf gkfVar, int i, byte b) {
        this.a = b;
        this.b = gkfVar;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gkf gkfVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new bkf(gkfVar, i, (byte) 2));
                return;
            case 1:
                nm.h3(new bkf(gkfVar, i, (byte) 3));
                return;
            case 2:
                gkfVar.c(i);
                return;
            default:
                gkfVar.a(i);
                return;
        }
    }
}
