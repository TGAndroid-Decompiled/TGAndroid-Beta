package defpackage;
public final class i64 extends j64 {
    public final qxb c;

    public i64(long j, qxb qxbVar) {
        super(j);
        this.c = qxbVar;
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
