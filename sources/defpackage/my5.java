package defpackage;
public final class my5 extends ufc {
    public final Object b;
    public boolean c;

    public my5(Object obj) {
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
        u95.m();
        return null;
    }
}
