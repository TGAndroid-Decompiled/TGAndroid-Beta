package defpackage;
public final class k74 extends l74 {
    public final b1c c;

    public k74(long j, b1c b1cVar) {
        super(j);
        this.c = b1cVar;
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
