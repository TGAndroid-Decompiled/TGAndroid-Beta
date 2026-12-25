package defpackage;
public final class q76 extends wtc {
    public final Object b;
    public boolean c;

    public q76(Object obj) {
        super((byte) 0);
        this.b = obj;
    }

    @Override
    public final boolean hasNext() {
        return !this.c;
    }

    @Override
    public final Object next() {
        if (!this.c) {
            this.c = true;
            return this.b;
        }
        bf5.n();
        return null;
    }
}
