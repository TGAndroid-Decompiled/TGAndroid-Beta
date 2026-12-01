package defpackage;
public final class c2b implements Runnable {
    public final byte a;
    public final d2b b;
    public final long c;

    public c2b(d2b d2bVar, long j, byte b) {
        this.a = b;
        this.b = d2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        d2b d2bVar = this.b;
        switch (b) {
            case 0:
                d2bVar.q.c0(d2bVar.b, d2bVar.c, this.c, true, true, d2bVar.n);
                return;
            default:
                d2bVar.q.c0(d2bVar.b, d2bVar.c, this.c, true, true, d2bVar.n);
                return;
        }
    }
}
