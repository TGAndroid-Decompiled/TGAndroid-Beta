package defpackage;
public final class uw5 extends tdc {
    public final Object b;
    public boolean c;

    public uw5(Object obj) {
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
        d85.m();
        return null;
    }
}
