package defpackage;
public final class g16 extends fkc {
    public final Object b;
    public boolean c;

    public g16(Object obj) {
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
        j95.p();
        return null;
    }
}
