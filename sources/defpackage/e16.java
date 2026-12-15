package defpackage;
public final class e16 extends dkc {
    public final Object b;
    public boolean c;

    public e16(Object obj) {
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
        h95.p();
        return null;
    }
}
