package defpackage;
public final class h64 extends i64 {
    public final sxb c;

    public h64(long j, sxb sxbVar) {
        super(j);
        this.c = sxbVar;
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
