package defpackage;
public final class l76 extends jee {
    public final Object b;
    public boolean c;

    public l76(Object obj) {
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
        ye5.p();
        return null;
    }
}
