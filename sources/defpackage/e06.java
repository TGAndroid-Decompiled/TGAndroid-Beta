package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class e06 implements Iterator {
    public static final e06 a;
    public static final e06[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new e06[]{r0};
    }

    public static e06 valueOf(String str) {
        return (e06) Enum.valueOf(e06.class, str);
    }

    public static e06[] values() {
        return (e06[]) b.clone();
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
        g5f.o("no calls to next() since the last call to remove()", false);
    }
}
