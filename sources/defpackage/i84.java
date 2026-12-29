package defpackage;
public final class i84 extends j84 {
    public final uqe c;

    public i84(long j, uqe uqeVar) {
        super(j);
        this.c = uqeVar;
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
