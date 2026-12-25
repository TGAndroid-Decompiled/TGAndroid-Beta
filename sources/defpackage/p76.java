package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class p76 implements Iterator {
    public static final p76 a;
    public static final p76[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new p76[]{r0};
    }

    public static p76 valueOf(String str) {
        return (p76) Enum.valueOf(p76.class, str);
    }

    public static p76[] values() {
        return (p76[]) b.clone();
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
        tjf.p("no calls to next() since the last call to remove()", false);
    }
}
