package defpackage;
public final class g74 extends h74 {
    public final h0c c;

    public g74(long j, h0c h0cVar) {
        super(j);
        this.c = h0cVar;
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
