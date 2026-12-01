package defpackage;
public final class tx5 extends yec {
    public final Object b;
    public boolean c;

    public tx5(Object obj) {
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
        b95.m();
        return null;
    }
}
