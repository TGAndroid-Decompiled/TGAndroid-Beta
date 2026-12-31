package defpackage;
public final class h64 extends i64 {
    public final rze c;

    public h64(long j, rze rzeVar) {
        super(j);
        this.c = rzeVar;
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
