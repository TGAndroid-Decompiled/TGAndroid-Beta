package defpackage;
public final class pgb implements Runnable {
    public final byte a;
    public final qgb b;
    public final long c;

    public pgb(qgb qgbVar, long j, byte b) {
        this.a = b;
        this.b = qgbVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qgb qgbVar = this.b;
        switch (b) {
            case 0:
                qgbVar.q.c0(qgbVar.b, qgbVar.c, this.c, true, true, qgbVar.n);
                return;
            default:
                qgbVar.q.c0(qgbVar.b, qgbVar.c, this.c, true, true, qgbVar.n);
                return;
        }
    }
}
