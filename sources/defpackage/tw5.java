package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class tw5 implements Iterator {
    public static final tw5 a;
    public static final tw5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new tw5[]{r0};
    }

    public static tw5 valueOf(String str) {
        return (tw5) Enum.valueOf(tw5.class, str);
    }

    public static tw5[] values() {
        return (tw5[]) b.clone();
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
        u0f.o("no calls to next() since the last call to remove()", false);
    }
}
