package defpackage;
public final class e7b implements Runnable {
    public final byte a;
    public final f7b b;
    public final long c;

    public e7b(f7b f7bVar, long j, byte b) {
        this.a = b;
        this.b = f7bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f7b f7bVar = this.b;
        switch (b) {
            case 0:
                f7bVar.q.c0(f7bVar.b, f7bVar.c, this.c, true, true, f7bVar.n);
                return;
            default:
                f7bVar.q.c0(f7bVar.b, f7bVar.c, this.c, true, true, f7bVar.n);
                return;
        }
    }
}
