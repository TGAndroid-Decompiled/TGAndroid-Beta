package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class iy5 implements Iterator {
    public static final iy5 a;
    public static final iy5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new iy5[]{r0};
    }

    public static iy5 valueOf(String str) {
        return (iy5) Enum.valueOf(iy5.class, str);
    }

    public static iy5[] values() {
        return (iy5[]) b.clone();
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
        a7i.p("no calls to next() since the last call to remove()", false);
    }
}
