package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class k66 implements Iterator {
    public static final k66 a;
    public static final k66[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new k66[]{r0};
    }

    public static k66 valueOf(String str) {
        return (k66) Enum.valueOf(k66.class, str);
    }

    public static k66[] values() {
        return (k66[]) b.clone();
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
        nif.p("no calls to next() since the last call to remove()", false);
    }
}
