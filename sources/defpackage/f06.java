package defpackage;
public final class f06 extends bic {
    public final Object b;
    public boolean c;

    public f06(Object obj) {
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
        pb5.n();
        return null;
    }
}
