package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
public final class f16 implements Iterator {
    public static final f16 a;
    public static final f16[] b;

    static {
        ?? r0 = new Enum("INSTANCE", 0);
        a = r0;
        b = new f16[]{r0};
    }

    public static f16 valueOf(String str) {
        return (f16) Enum.valueOf(f16.class, str);
    }

    public static f16[] values() {
        return (f16[]) b.clone();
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
        o7f.o("no calls to next() since the last call to remove()", false);
    }
}
