package defpackage;
public final class ice extends mcc {
    public boolean b;
    public final Object c;

    public ice(Object obj) {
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
        kr5.n();
        return null;
    }
}
