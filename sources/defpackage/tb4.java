package defpackage;

import java.util.HashMap;
public final class tb4 extends h3a {
    public final HashMap e = new HashMap();

    @Override
    public final e3a c(Object obj) {
        return (e3a) this.e.get(obj);
    }

    @Override
    public final Object i(Object obj) {
        Object i = super.i(obj);
        this.e.remove(obj);
        return i;
    }
}
