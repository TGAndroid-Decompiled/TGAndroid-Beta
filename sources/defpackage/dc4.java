package defpackage;
public final class dc4 extends ec4 {
    public final ndc c;

    public dc4(long j, ndc ndcVar) {
        super(j);
        this.c = ndcVar;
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
