package defpackage;
public final class p5b implements Runnable {
    public final byte a;
    public final q5b b;
    public final long c;

    public p5b(q5b q5bVar, long j, byte b) {
        this.a = b;
        this.b = q5bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q5b q5bVar = this.b;
        switch (b) {
            case 0:
                q5bVar.q.c0(q5bVar.b, q5bVar.c, this.c, true, true, q5bVar.n);
                return;
            default:
                q5bVar.q.c0(q5bVar.b, q5bVar.c, this.c, true, true, q5bVar.n);
                return;
        }
    }
}
