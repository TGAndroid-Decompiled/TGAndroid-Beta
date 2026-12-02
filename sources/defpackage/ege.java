package defpackage;
public final class ege extends vfc {
    public boolean b;
    public final Object c;

    public ege(Object obj) {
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
        v95.m();
        return null;
    }
}
