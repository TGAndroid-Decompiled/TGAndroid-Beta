package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class d16 implements Iterator {
    public static final d16 a;
    public static final d16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new d16[]{r0};
    }

    public static d16 valueOf(String str) {
        return (d16) Enum.valueOf(d16.class, str);
    }

    public static d16[] values() {
        return (d16[]) b.clone();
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
        m7f.o("no calls to next() since the last call to remove()", false);
    }
}
