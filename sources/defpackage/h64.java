package defpackage;
public final class h64 extends i64 {
    public final nxb c;

    public h64(long j, nxb nxbVar) {
        super(j);
        this.c = nxbVar;
    }

    @Override
    public final void run() {
        this.c.run();
    }

    @Override
    public final String toString() {
        return super.toString() + this.c;
    }
}
