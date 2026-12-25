package defpackage;
public final class bc4 extends cc4 {
    public final dcc c;

    public bc4(long j, dcc dccVar) {
        super(j);
        this.c = dccVar;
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
