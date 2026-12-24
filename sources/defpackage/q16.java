package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class q16 implements Iterator {
    public static final q16 a;
    public static final q16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new q16[]{r0};
    }

    public static q16 valueOf(String str) {
        return (q16) Enum.valueOf(q16.class, str);
    }

    public static q16[] values() {
        return (q16[]) b.clone();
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
        uaf.o("no calls to next() since the last call to remove()", false);
    }
}
