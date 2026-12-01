package defpackage;
public final class g2b implements Runnable {
    public final byte a;
    public final h2b b;
    public final long c;

    public g2b(h2b h2bVar, long j, byte b) {
        this.a = b;
        this.b = h2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h2b h2bVar = this.b;
        switch (b) {
            case 0:
                h2bVar.q.c0(h2bVar.b, h2bVar.c, this.c, true, true, h2bVar.n);
                return;
            default:
                h2bVar.q.c0(h2bVar.b, h2bVar.c, this.c, true, true, h2bVar.n);
                return;
        }
    }
}
