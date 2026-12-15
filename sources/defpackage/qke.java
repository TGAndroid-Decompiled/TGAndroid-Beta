package defpackage;
public final class qke extends fkc {
    public boolean b;
    public final Object c;

    public qke(Object obj) {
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
        j95.p();
        return null;
    }
}
