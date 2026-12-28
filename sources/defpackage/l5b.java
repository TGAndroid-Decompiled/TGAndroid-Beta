package defpackage;
public final class l5b implements Runnable {
    public final byte a;
    public final m5b b;
    public final long c;

    public l5b(m5b m5bVar, long j, byte b) {
        this.a = b;
        this.b = m5bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m5b m5bVar = this.b;
        switch (b) {
            case 0:
                m5bVar.q.c0(m5bVar.b, m5bVar.c, this.c, true, true, m5bVar.n);
                return;
            default:
                m5bVar.q.c0(m5bVar.b, m5bVar.c, this.c, true, true, m5bVar.n);
                return;
        }
    }
}
