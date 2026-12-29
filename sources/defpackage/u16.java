package defpackage;
public final class u16 extends s8f {
    public final Object b;
    public boolean c;

    public u16(Object obj) {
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
        wa5.o();
        return null;
    }
}
