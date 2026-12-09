package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class g06 implements Iterator {
    public static final g06 a;
    public static final g06[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new g06[]{r0};
    }

    public static g06 valueOf(String str) {
        return (g06) Enum.valueOf(g06.class, str);
    }

    public static g06[] values() {
        return (g06[]) b.clone();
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
        p5f.o("no calls to next() since the last call to remove()", false);
    }
}
