package defpackage;
public final class the extends khc {
    public boolean b;
    public final Object c;

    public the(Object obj) {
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
        ea5.o();
        return null;
    }
}
