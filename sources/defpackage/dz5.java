package defpackage;
public final class dz5 extends rhc {
    public final Object b;
    public boolean c;

    public dz5(Object obj) {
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
        ka5.n();
        return null;
    }
}
