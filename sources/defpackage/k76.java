package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class k76 implements Iterator {
    public static final k76 a;
    public static final k76[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new k76[]{r0};
    }

    public static k76 valueOf(String str) {
        return (k76) Enum.valueOf(k76.class, str);
    }

    public static k76[] values() {
        return (k76[]) b.clone();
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
        i4h.p("no calls to next() since the last call to remove()", false);
    }
}
