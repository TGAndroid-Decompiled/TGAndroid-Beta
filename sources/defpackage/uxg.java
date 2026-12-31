package defpackage;
public final class uxg extends vgf {
    public static final Object c = new Object();
    public Object b;

    public uxg(Object obj) {
        super((byte) 10);
        this.b = obj;
    }

    @Override
    public final boolean hasNext() {
        if (this.b != c) {
            return true;
        }
        return false;
    }

    @Override
    public final Object next() {
        Object obj = this.b;
        Object obj2 = c;
        if (obj != obj2) {
            this.b = obj2;
            return obj;
        }
        c85.o();
        return null;
    }
}
