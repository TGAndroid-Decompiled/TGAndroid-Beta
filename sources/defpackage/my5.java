package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class my5 implements Iterator {
    public static final my5 a;
    public static final my5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new my5[]{r0};
    }

    public static my5 valueOf(String str) {
        return (my5) Enum.valueOf(my5.class, str);
    }

    public static my5[] values() {
        return (my5[]) b.clone();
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
        w2f.o("no calls to next() since the last call to remove()", false);
    }
}
