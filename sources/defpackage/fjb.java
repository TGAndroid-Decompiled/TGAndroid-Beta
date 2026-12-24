package defpackage;
public final class fjb implements Runnable {
    public final byte a;
    public final wjb b;
    public final int c;
    public final int d;

    public fjb(wjb wjbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = wjbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        wjb wjbVar = this.b;
        switch (b) {
            case 0:
                wjbVar.f(i2 + 1, i + 1);
                return;
            default:
                if (!wjbVar.i && i2 == wjbVar.h) {
                    if (wjbVar.m == i) {
                        wjbVar.m = -1;
                    }
                    wjbVar.A = false;
                    wjbVar.o();
                    return;
                }
                return;
        }
    }
}
