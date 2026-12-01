package defpackage;
public final class f2b implements Runnable {
    public final byte a;
    public final g2b b;
    public final long c;

    public f2b(g2b g2bVar, long j, byte b) {
        this.a = b;
        this.b = g2bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g2b g2bVar = this.b;
        switch (b) {
            case 0:
                g2bVar.q.c0(g2bVar.b, g2bVar.c, this.c, true, true, g2bVar.n);
                return;
            default:
                g2bVar.q.c0(g2bVar.b, g2bVar.c, this.c, true, true, g2bVar.n);
                return;
        }
    }
}
