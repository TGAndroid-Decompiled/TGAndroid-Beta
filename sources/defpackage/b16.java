package defpackage;
public final class b16 extends ujc {
    public final Object b;
    public boolean c;

    public b16(Object obj) {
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
        e95.p();
        return null;
    }
}
