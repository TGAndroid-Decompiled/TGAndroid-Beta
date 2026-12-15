package defpackage;
public final class b7b implements Runnable {
    public final byte a;
    public final c7b b;
    public final long c;

    public b7b(c7b c7bVar, long j, byte b) {
        this.a = b;
        this.b = c7bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c7b c7bVar = this.b;
        switch (b) {
            case 0:
                c7bVar.q.c0(c7bVar.b, c7bVar.c, this.c, true, true, c7bVar.n);
                return;
            default:
                c7bVar.q.c0(c7bVar.b, c7bVar.c, this.c, true, true, c7bVar.n);
                return;
        }
    }
}
