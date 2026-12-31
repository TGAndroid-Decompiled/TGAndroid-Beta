package defpackage;
public final class i0b implements Runnable {
    public final byte a;
    public final j0b b;
    public final long c;

    public i0b(j0b j0bVar, long j, byte b) {
        this.a = b;
        this.b = j0bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j0b j0bVar = this.b;
        switch (b) {
            case 0:
                j0bVar.q.c0(j0bVar.b, j0bVar.c, this.c, true, true, j0bVar.n);
                return;
            default:
                j0bVar.q.c0(j0bVar.b, j0bVar.c, this.c, true, true, j0bVar.n);
                return;
        }
    }
}
