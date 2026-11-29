package defpackage;
public final class b0b implements Runnable {
    public final byte a;
    public final c0b b;
    public final long c;

    public b0b(c0b c0bVar, long j, byte b) {
        this.a = b;
        this.b = c0bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c0b c0bVar = this.b;
        switch (b) {
            case 0:
                c0bVar.q.c0(c0bVar.b, c0bVar.c, this.c, true, true, c0bVar.n);
                return;
            default:
                c0bVar.q.c0(c0bVar.b, c0bVar.c, this.c, true, true, c0bVar.n);
                return;
        }
    }
}
