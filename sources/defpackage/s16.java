package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class s16 implements Iterator {
    public static final s16 a;
    public static final s16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new s16[]{r0};
    }

    public static s16 valueOf(String str) {
        return (s16) Enum.valueOf(s16.class, str);
    }

    public static s16[] values() {
        return (s16[]) b.clone();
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
        evh.p("no calls to next() since the last call to remove()", false);
    }
}
