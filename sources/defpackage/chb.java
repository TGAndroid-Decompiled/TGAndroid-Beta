package defpackage;
public final class chb implements Runnable {
    public final byte a;
    public final uhb b;
    public final int c;
    public final int d;

    public chb(uhb uhbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = uhbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        uhb uhbVar = this.b;
        switch (b) {
            case 0:
                uhbVar.g(i2 + 1, i + 1);
                return;
            default:
                if (!uhbVar.i && i2 == uhbVar.h) {
                    if (uhbVar.m == i) {
                        uhbVar.m = -1;
                    }
                    uhbVar.A = false;
                    uhbVar.q();
                    return;
                }
                return;
        }
    }
}
