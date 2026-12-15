package defpackage;
public final class d7b implements Runnable {
    public final byte a;
    public final e7b b;
    public final long c;

    public d7b(e7b e7bVar, long j, byte b) {
        this.a = b;
        this.b = e7bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e7b e7bVar = this.b;
        switch (b) {
            case 0:
                e7bVar.q.c0(e7bVar.b, e7bVar.c, this.c, true, true, e7bVar.n);
                return;
            default:
                e7bVar.q.c0(e7bVar.b, e7bVar.c, this.c, true, true, e7bVar.n);
                return;
        }
    }
}
