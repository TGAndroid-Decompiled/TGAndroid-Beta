package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class ny5 implements Iterator {
    public static final ny5 a;
    public static final ny5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new ny5[]{r0};
    }

    public static ny5 valueOf(String str) {
        return (ny5) Enum.valueOf(ny5.class, str);
    }

    public static ny5[] values() {
        return (ny5[]) b.clone();
    }

    @Override
    public final boolean hasNext() {
        return false;
    }

    @Override
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override
    public final void remove() {
        v2f.o("no calls to next() since the last call to remove()", false);
    }
}
