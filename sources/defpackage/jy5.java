package defpackage;
public final class jy5 extends vgf {
    public final Object b;
    public boolean c;

    public jy5(Object obj) {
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
        c85.o();
        return null;
    }
}
