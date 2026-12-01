package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class rx5 implements Iterator {
    public static final rx5 a;
    public static final rx5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new rx5[]{r0};
    }

    public static rx5 valueOf(String str) {
        return (rx5) Enum.valueOf(rx5.class, str);
    }

    public static rx5[] values() {
        return (rx5[]) b.clone();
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
        u1f.o("no calls to next() since the last call to remove()", false);
    }
}
