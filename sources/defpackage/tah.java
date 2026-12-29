package defpackage;
public final class tah extends s8f {
    public boolean b;
    public final Object c;

    public tah(Object obj) {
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
        wa5.o();
        return null;
    }
}
