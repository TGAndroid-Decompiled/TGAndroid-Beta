package defpackage;
public final class sx5 extends afc {
    public final Object b;
    public boolean c;

    public sx5(Object obj) {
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
        a95.m();
        return null;
    }
}
