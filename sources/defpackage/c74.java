package defpackage;
public final class c74 extends d74 {
    public final kyb c;

    public c74(long j, kyb kybVar) {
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
