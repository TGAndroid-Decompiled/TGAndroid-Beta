package defpackage;
public final class l66 extends xsc {
    public final Object b;
    public boolean c;

    public l66(Object obj) {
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
        wd5.o();
        return null;
    }
}
