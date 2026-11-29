package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class lw5 implements Iterator {
    public static final lw5 a;
    public static final lw5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new lw5[]{r0};
    }

    public static lw5 valueOf(String str) {
        return (lw5) Enum.valueOf(lw5.class, str);
    }

    public static lw5[] values() {
        return (lw5[]) b.clone();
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
        kze.o("no calls to next() since the last call to remove()", false);
    }
}
