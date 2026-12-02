package defpackage;
public final class c74 extends d74 {
    public final lyb c;

    public c74(long j, lyb lybVar) {
        super(j);
        this.c = lybVar;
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
