package defpackage;
public final class r16 extends xmc {
    public final Object b;
    public boolean c;

    public r16(Object obj) {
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
        ad5.n();
        return null;
    }
}
