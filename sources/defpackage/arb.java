package defpackage;
public final class arb implements Runnable {
    public final byte a;
    public final qrb b;
    public final int c;
    public final int d;

    public arb(qrb qrbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = qrbVar;
        this.c = i;
        this.d = i2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        qrb qrbVar = this.b;
        switch (b) {
            case 0:
                qrbVar.f(i2 + 1, i + 1);
                return;
            default:
                if (!qrbVar.i && i2 == qrbVar.h) {
                    if (qrbVar.m == i) {
                        qrbVar.m = -1;
                    }
                    qrbVar.A = false;
                    qrbVar.o();
                    return;
                }
                return;
        }
    }
}
