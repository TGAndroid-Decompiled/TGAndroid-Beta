package defpackage;
public final class h84 extends i84 {
    public final tne c;

    public h84(long j, tne tneVar) {
        super(j);
        this.c = tneVar;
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
