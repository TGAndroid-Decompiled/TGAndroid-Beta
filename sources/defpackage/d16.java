package defpackage;
public final class d16 extends bkc {
    public final Object b;
    public boolean c;

    public d16(Object obj) {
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
        g95.p();
        return null;
    }
}
