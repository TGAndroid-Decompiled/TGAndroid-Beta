package defpackage;
public final class a7b implements Runnable {
    public final byte a;
    public final b7b b;
    public final long c;

    public a7b(b7b b7bVar, long j, byte b) {
        this.a = b;
        this.b = b7bVar;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b7b b7bVar = this.b;
        switch (b) {
            case 0:
                b7bVar.q.c0(b7bVar.b, b7bVar.c, this.c, true, true, b7bVar.n);
                return;
            default:
                b7bVar.q.c0(b7bVar.b, b7bVar.c, this.c, true, true, b7bVar.n);
                return;
        }
    }
}
