package defpackage;
public final class f64 extends g64 {
    public final pvb c;

    public f64(long j, pvb pvbVar) {
        super(j);
        this.c = pvbVar;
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
