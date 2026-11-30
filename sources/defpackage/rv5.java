package defpackage;
public final class rv5 extends mcc {
    public final Object b;
    public boolean c;

    public rv5(Object obj) {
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
        kr5.n();
        return null;
    }
}
