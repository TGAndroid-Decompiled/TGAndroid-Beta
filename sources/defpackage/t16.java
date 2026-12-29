package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class t16 implements Iterator {
    public static final t16 a;
    public static final t16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new t16[]{r0};
    }

    public static t16 valueOf(String str) {
        return (t16) Enum.valueOf(t16.class, str);
    }

    public static t16[] values() {
        return (t16[]) b.clone();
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
        wyh.p("no calls to next() since the last call to remove()", false);
    }
}
