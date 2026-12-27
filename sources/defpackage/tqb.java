package defpackage;
public final class tqb implements Runnable {
    public final byte a;
    public final jrb b;
    public final int c;
    public final int d;

    public tqb(jrb jrbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = jrbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        jrb jrbVar = this.b;
        switch (b) {
            case 0:
                jrbVar.f(i2 + 1, i + 1);
                return;
            default:
                if (!jrbVar.i && i2 == jrbVar.h) {
                    if (jrbVar.m == i) {
                        jrbVar.m = -1;
                    }
                    jrbVar.A = false;
                    jrbVar.o();
                    return;
                }
                return;
        }
    }
}
