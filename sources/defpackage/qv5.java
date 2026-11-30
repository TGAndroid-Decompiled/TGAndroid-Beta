package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class qv5 implements Iterator {
    public static final qv5 a;
    public static final qv5[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new qv5[]{r0};
    }

    public static qv5 valueOf(String str) {
        return (qv5) Enum.valueOf(qv5.class, str);
    }

    public static qv5[] values() {
        return (qv5[]) b.clone();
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
        yye.o("no calls to next() since the last call to remove()", false);
    }
}
