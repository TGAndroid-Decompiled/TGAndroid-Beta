package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class cz5 implements Iterator {
    public static final cz5 a;
    public static final cz5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new cz5[]{r0};
    }

    public static cz5 valueOf(String str) {
        return (cz5) Enum.valueOf(cz5.class, str);
    }

    public static cz5[] values() {
        return (cz5[]) b.clone();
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
        u4f.o("no calls to next() since the last call to remove()", false);
    }
}
