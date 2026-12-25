package defpackage;
public final class bqb implements Runnable {
    public final byte a;
    public final rqb b;
    public final int c;
    public final int d;

    public bqb(rqb rqbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = rqbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        rqb rqbVar = this.b;
        switch (b) {
            case 0:
                rqbVar.f(i2 + 1, i + 1);
                return;
            default:
                if (!rqbVar.i && i2 == rqbVar.h) {
                    if (rqbVar.m == i) {
                        rqbVar.m = -1;
                    }
                    rqbVar.A = false;
                    rqbVar.o();
                    return;
                }
                return;
        }
    }
}
