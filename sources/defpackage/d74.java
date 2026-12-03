package defpackage;
public final class d74 extends e74 {
    public final kyb c;

    public d74(long j, kyb kybVar) {
        super(j);
        this.c = kybVar;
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
