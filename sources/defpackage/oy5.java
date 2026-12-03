package defpackage;
public final class oy5 extends vfc {
    public final Object b;
    public boolean c;

    public oy5(Object obj) {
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
        w95.o();
        return null;
    }
}
