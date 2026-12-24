package defpackage;
public final class lxe extends fvc {
    public boolean b;
    public final Object c;

    public lxe(Object obj) {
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
        ff5.o();
        return null;
    }
}
