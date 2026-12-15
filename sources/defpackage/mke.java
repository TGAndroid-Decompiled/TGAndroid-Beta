package defpackage;
public final class mke extends bkc {
    public boolean b;
    public final Object c;

    public mke(Object obj) {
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
        g95.p();
        return null;
    }
}
