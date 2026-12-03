package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class ly5 implements Iterator {
    public static final ly5 a;
    public static final ly5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new ly5[]{r0};
    }

    public static ly5 valueOf(String str) {
        return (ly5) Enum.valueOf(ly5.class, str);
    }

    public static ly5[] values() {
        return (ly5[]) b.clone();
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
