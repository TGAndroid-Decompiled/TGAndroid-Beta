package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class s76 implements Iterator {
    public static final s76 a;
    public static final s76[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new s76[]{r0};
    }

    public static s76 valueOf(String str) {
        return (s76) Enum.valueOf(s76.class, str);
    }

    public static s76[] values() {
        return (s76[]) b.clone();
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
        alf.p("no calls to next() since the last call to remove()", false);
    }
}
