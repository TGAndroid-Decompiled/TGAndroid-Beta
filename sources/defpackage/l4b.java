package defpackage;
public final class l4b implements Runnable {
    public final byte a;
    public final m4b b;
    public final long c;

    public l4b(m4b m4bVar, long j, byte b) {
        this.a = b;
        this.b = m4bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m4b m4bVar = this.b;
        switch (b) {
            case 0:
                m4bVar.q.c0(m4bVar.b, m4bVar.c, this.c, true, true, m4bVar.n);
                return;
            default:
                m4bVar.q.c0(m4bVar.b, m4bVar.c, this.c, true, true, m4bVar.n);
                return;
        }
    }
}
