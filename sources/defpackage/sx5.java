package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class sx5 implements Iterator {
    public static final sx5 a;
    public static final sx5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new sx5[]{r0};
    }

    public static sx5 valueOf(String str) {
        return (sx5) Enum.valueOf(sx5.class, str);
    }

    public static sx5[] values() {
        return (sx5[]) b.clone();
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
        x1f.o("no calls to next() since the last call to remove()", false);
    }
}
