package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class a16 implements Iterator {
    public static final a16 a;
    public static final a16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new a16[]{r0};
    }

    public static a16 valueOf(String str) {
        return (a16) Enum.valueOf(a16.class, str);
    }

    public static a16[] values() {
        return (a16[]) b.clone();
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
        a7f.o("no calls to next() since the last call to remove()", false);
    }
}
