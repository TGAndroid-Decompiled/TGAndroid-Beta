package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class c16 implements Iterator {
    public static final c16 a;
    public static final c16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new c16[]{r0};
    }

    public static c16 valueOf(String str) {
        return (c16) Enum.valueOf(c16.class, str);
    }

    public static c16[] values() {
        return (c16[]) b.clone();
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
        k7f.o("no calls to next() since the last call to remove()", false);
    }
}
