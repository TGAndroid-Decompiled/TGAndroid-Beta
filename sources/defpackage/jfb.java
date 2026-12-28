package defpackage;
public final class jfb implements Runnable {
    public final byte a;
    public final zfb b;
    public final int c;
    public final int d;

    public jfb(zfb zfbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = zfbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        zfb zfbVar = this.b;
        switch (b) {
            case 0:
                zfbVar.f(i2 + 1, i + 1);
                return;
            default:
                if (!zfbVar.i && i2 == zfbVar.h) {
                    if (zfbVar.m == i) {
                        zfbVar.m = -1;
                    }
                    zfbVar.A = false;
                    zfbVar.o();
                    return;
                }
                return;
        }
    }
}
