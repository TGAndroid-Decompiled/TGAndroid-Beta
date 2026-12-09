package defpackage;
public final class rie extends lic {
    public boolean b;
    public final Object c;

    public rie(Object obj) {
        super((byte) 12);
        this.c = obj;
    }

    @Override
    public final boolean hasNext() {
        if (!this.b) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        if (!this.b) {
            this.b = true;
            return this.c;
        }
        pb5.o();
        return null;
    }
}
