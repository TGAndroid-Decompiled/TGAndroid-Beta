package defpackage;
public final class u4b implements Runnable {
    public final byte a;
    public final v4b b;
    public final long c;

    public u4b(v4b v4bVar, long j, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v4b v4bVar = this.b;
        switch (b) {
            case 0:
                v4bVar.q.c0(v4bVar.b, v4bVar.c, this.c, true, true, v4bVar.n);
                return;
            default:
                v4bVar.q.c0(v4bVar.b, v4bVar.c, this.c, true, true, v4bVar.n);
                return;
        }
    }
}
