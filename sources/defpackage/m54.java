package defpackage;
public final class m54 extends n54 {
    public final kwb c;

    public m54(long j, kwb kwbVar) {
        super(j);
        this.c = kwbVar;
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
