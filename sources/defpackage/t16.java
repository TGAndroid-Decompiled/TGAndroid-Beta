package defpackage;
public final class t16 extends b5f {
    public final Object b;
    public boolean c;

    public t16(Object obj) {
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
        ua5.n();
        return null;
    }
}
