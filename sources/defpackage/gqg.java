package defpackage;
public final class gqg extends s8f {
    public static final Object c = new Object();
    public Object b;

    public gqg(Object obj) {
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
        wa5.o();
        return null;
    }
}
