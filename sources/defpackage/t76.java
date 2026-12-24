package defpackage;
public final class t76 extends fvc {
    public final Object b;
    public boolean c;

    public t76(Object obj) {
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
        ff5.o();
        return null;
    }
}
