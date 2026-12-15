package defpackage;
public final class a84 extends b84 {
    public final z2c c;

    public a84(long j, z2c z2cVar) {
        super(j);
        this.c = z2cVar;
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
