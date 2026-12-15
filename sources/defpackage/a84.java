package defpackage;
public final class a84 extends b84 {
    public final x2c c;

    public a84(long j, x2c x2cVar) {
        super(j);
        this.c = x2cVar;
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
