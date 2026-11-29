package defpackage;
public final class mw5 extends xcc {
    public final Object b;
    public boolean c;

    public mw5(Object obj) {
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
        no5.n();
        return null;
    }
}
