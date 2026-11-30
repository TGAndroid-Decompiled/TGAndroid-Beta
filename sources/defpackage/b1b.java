package defpackage;
public final class b1b implements Runnable {
    public final byte a;
    public final c1b b;
    public final long c;

    public b1b(c1b c1bVar, long j, byte b) {
        this.a = b;
        this.b = c1bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c1b c1bVar = this.b;
        switch (b) {
            case 0:
                c1bVar.q.c0(c1bVar.b, c1bVar.c, this.c, true, true, c1bVar.n);
                return;
            default:
                c1bVar.q.c0(c1bVar.b, c1bVar.c, this.c, true, true, c1bVar.n);
                return;
        }
    }
}
