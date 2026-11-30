package defpackage;
public final class cee extends tdc {
    public boolean b;
    public final Object c;

    public cee(Object obj) {
        super((byte) 12);
        this.c = obj;
    }

    @Override
    public final boolean hasNext() {
        if (!this.b) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        if (!this.b) {
            this.b = true;
            return this.c;
        }
        d85.m();
        return null;
    }
}
